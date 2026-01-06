package com.jk.project.ExpenseTracker.service;
import com.jk.project.ExpenseTracker.model.ExpenseData;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.jk.project.ExpenseTracker.repo.ExpenseRepo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {
    ExpenseRepo repo;

    public ExpenseService(ExpenseRepo repo){
        this.repo = repo;

    }

    public List<ExpenseData> getAllExpenseData(){
        return repo.findAll();
    }


    public ResponseEntity<Map<String,String>> addNewExpenses(ExpenseData expenseData) {

        try {
            var savedEntity = repo.save(expenseData);
            if(savedEntity.getId() != null){
                return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                        "status","success",
                        "msg","added successfully ",
                        "value","\t Id: " + savedEntity.getId().toString()));
            }
            else{
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of(
                        "status","failed",
                        "msg","failed to add",
                        "value","\t Id: "+savedEntity.getId().toString()));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status","error",
                    "msg","Execution Terminated !",
                    "value",e.getMessage()));
        }
    }
}
