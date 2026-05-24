package com.trackmint.trackmint.controller;

import com.trackmint.trackmint.entity.Income;
import com.trackmint.trackmint.service.IncomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/income")
@CrossOrigin("*")
public class IncomeController {

    @Autowired
    private IncomeService incomeService;

    // ✅ ADD INCOME WITH USER
    @PostMapping("/add/{userId}")
    public Income addIncome(@RequestBody Income income,
                            @PathVariable Long userId){
        return incomeService.addIncome(income, userId);
    }

    // ✅ GET USER INCOME
    @GetMapping("/all/{userId}")
    public List<Income> getIncome(@PathVariable Long userId){
        return incomeService.getIncomeByUser(userId);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public void deleteIncome(@PathVariable Long id){
        incomeService.deleteIncome(id);
    }
}