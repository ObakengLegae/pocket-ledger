package com.pocketledger.repository;

import com.pocketledger.domain.Expense;

import java.util.List;
import java.util.Optional;

public interface ExpenseRepository {

    /**
     * @return A list of expenses, sorted by recent date first
     */
    List<Expense> findAll();

    /**
     * @param id The expense id
     * @return An expense or Optional.empty()
     */
    Optional<Expense> findById(Long id);
}
