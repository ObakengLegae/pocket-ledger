package com.pocketledger.web;

import com.pocketledger.domain.Expense;
import com.pocketledger.repository.ExpenseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class ExpensesController {
    private final ExpenseRepository expenses;

    public ExpensesController(ExpenseRepository expenses) {
        this.expenses = expenses;
    }
    @GetMapping("/expenses")
    public String expenses(Model model) {
        model.addAttribute("expenses", this.expenses.findAll());
        model.addAttribute("totalSpent", totalExpenses());
        return "expenses/list";
    }

    @GetMapping("/expenses/{id}")
    public String expense(@PathVariable Long id, Model model) {
        Expense expense = this.expenses.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Expense not found"));
        model.addAttribute("expense", expense);
        return "expenses/detail";
    }

    private BigDecimal totalExpenses() {
        List<Expense> expenses = this.expenses.findAll();
        BigDecimal total = BigDecimal.ZERO;

        for (Expense expense: expenses) {
            total.add(expense.amount());
        }
        return total;
    }
}
