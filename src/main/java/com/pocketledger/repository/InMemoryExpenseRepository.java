package com.pocketledger.repository;

import com.pocketledger.domain.Category;
import com.pocketledger.domain.Expense;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryExpenseRepository implements ExpenseRepository{
    private final ConcurrentHashMap<Long, Expense> expenses = new ConcurrentHashMap<>();
    private final AtomicLong idSequence = new AtomicLong(1);

    public InMemoryExpenseRepository() {
        seedExpenses();
    }

    private void seedExpenses() {
        addExpense("Monthly Apartment Rent - Sandton", new BigDecimal("11500.00"), Category.HOUSING, LocalDate.of(2026, 12, 1));
        addExpense("Woolworths Food - Weekly Groceries", new BigDecimal("1324.97"), Category.FOOD, LocalDate.of(2026, 12, 3));
        addExpense("Engen - Unleaded Petrol (Full Tank)", new BigDecimal("1432.43"), Category.TRANSPORT, LocalDate.of(2026, 12, 5));
        addExpense("Prepaid Electricity Voucher", new BigDecimal("850.00"), Category.UTILITIES, LocalDate.of(2026, 12, 7));
        addExpense("Virgin Active Monthly Membership", new BigDecimal("1090.00"), Category.HEALTH, LocalDate.of(2026, 12, 9));
        addExpense("Uber Trip - Sandton to Rosebank", new BigDecimal("135.00"), Category.TRANSPORT, LocalDate.of(2026, 12, 12));
        addExpense("Takealot - USB-C Hub & Desk Lamp", new BigDecimal("749.00"), Category.SHOPPING, LocalDate.of(2026, 12, 15));
        addExpense("Netflix Standard Subscription", new BigDecimal("159.00"), Category.ENTERTAINMENT, LocalDate.of(2026, 12, 18));
        addExpense("Nando's - Dinner for Two", new BigDecimal("385.00"), Category.FOOD, LocalDate.of(2026, 12, 21));
        addExpense("PostNet - Document Printing & Courier", new BigDecimal("215.50"), Category.OTHER, LocalDate.of(2026, 12, 26));
    }

    public Expense addExpense(String description, BigDecimal amount, Category category, LocalDate date) {
        long id = idSequence.getAndIncrement();
        Expense expense = new Expense(id, description, amount, category, date, null);
        expenses.put(id, expense);
        return expense;
    }

    @Override
    public List<Expense> findAll() {
        List<Expense> newestFirst = expenses.values().stream()
                .sorted(Comparator.comparing(Expense::date).reversed())
                .toList();
        return newestFirst;
    }

    @Override
    public Optional<Expense> findById(Long id) {
        return Optional.ofNullable(expenses.get(id));
    }
}
