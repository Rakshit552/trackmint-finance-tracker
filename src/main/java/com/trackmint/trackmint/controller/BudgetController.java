package com.trackmint.trackmint.controller;

import com.trackmint.trackmint.entity.Budget;
import com.trackmint.trackmint.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/budget")
@CrossOrigin("*")
public class BudgetController {

    @Autowired
    private BudgetService budgetService;

    @PostMapping("/set/{userId}")
    public Budget setBudget(@PathVariable Long userId,
                            @RequestParam Double amount){

        return budgetService.setBudget(amount, userId);
    }

    @GetMapping("/get/{userId}")
    public Budget getBudget(@PathVariable Long userId){
        return budgetService.getBudget(userId);
    }
}