package com.trackmint.trackmint.controller;

import com.trackmint.trackmint.repository.ExpenseRepository;
import com.trackmint.trackmint.repository.IncomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin("*")
public class DashboardController {

    @Autowired
    private IncomeRepository incomeRepository;

    @Autowired
    private ExpenseRepository expenseRepository;

    // @GetMapping("/summary")
    // public Map<String, Double> getSummary(){

    //     Double totalIncome = incomeRepository.getTotalIncome();
    //     Double totalExpense = expenseRepository.getTotalExpense();

    //     if(totalIncome == null){
    //         totalIncome = 0.0;
    //     }

    //     if(totalExpense == null){
    //         totalExpense = 0.0;
    //     }

    //     Double balance = totalIncome - totalExpense;

    //     Map<String, Double> response = new HashMap<>();

    //     response.put("totalIncome", totalIncome);
    //     response.put("totalExpense", totalExpense);
    //     response.put("balance", balance);

    //     return response;
    // }


    @GetMapping("/summary/{userId}")
public Map<String, Double> getSummary(@PathVariable Long userId){

    Double totalIncome = incomeRepository.getTotalIncomeByUser(userId);
    Double totalExpense = expenseRepository.getTotalExpenseByUser(userId);

    if(totalIncome == null) totalIncome = 0.0;
    if(totalExpense == null) totalExpense = 0.0;

    Double balance = totalIncome - totalExpense;

    Map<String, Double> response = new HashMap<>();

    response.put("totalIncome", totalIncome);
    response.put("totalExpense", totalExpense);
    response.put("balance", balance);

    return response;
}
}
