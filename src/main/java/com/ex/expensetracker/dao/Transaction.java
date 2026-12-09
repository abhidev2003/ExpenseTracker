package com.ex.expensetracker.dao;

import org.springframework.data.jpa.repository.JpaRepository;

public interface Transaction extends JpaRepository<Transaction,Long> {
}
