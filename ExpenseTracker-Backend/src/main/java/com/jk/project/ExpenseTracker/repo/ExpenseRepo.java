package com.jk.project.ExpenseTracker.repo;

import com.jk.project.ExpenseTracker.model.ExpenseData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface ExpenseRepo extends JpaRepository<ExpenseData,Long> {

}
