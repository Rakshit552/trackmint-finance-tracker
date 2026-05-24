package com.trackmint.trackmint.service;

import com.trackmint.trackmint.entity.Budget;
import com.trackmint.trackmint.entity.User;
import com.trackmint.trackmint.repository.BudgetRepository;
import com.trackmint.trackmint.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.YearMonth;

@Service
public class BudgetService {

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private UserRepository userRepository;

    public Budget setBudget(Double amount, Long userId){

        User user = userRepository.findById(userId).get();

        String currentMonth = YearMonth.now().toString();

        Budget budget = budgetRepository
                .findByUserIdAndMonth(userId, currentMonth)
                .orElse(new Budget());

        budget.setAmount(amount);
        budget.setMonth(currentMonth);
        budget.setUser(user);

        return budgetRepository.save(budget);
    }

    public Budget getBudget(Long userId){

        String currentMonth = YearMonth.now().toString();

        return budgetRepository
                .findByUserIdAndMonth(userId, currentMonth)
                .orElse(null);
    }
}
