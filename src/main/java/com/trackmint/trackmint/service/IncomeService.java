package com.trackmint.trackmint.service;

import com.trackmint.trackmint.entity.Income;
import com.trackmint.trackmint.entity.User;
import com.trackmint.trackmint.repository.IncomeRepository;
import com.trackmint.trackmint.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IncomeService {

    @Autowired
    private IncomeRepository incomeRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ ADD INCOME WITH USER
    public Income addIncome(Income income, Long userId){

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        income.setUser(user);
        income.setDate(LocalDateTime.now());

        return incomeRepository.save(income);
    }

    // ✅ GET USER INCOME
    public List<Income> getIncomeByUser(Long userId){
        return incomeRepository.findByUserId(userId);
    }

    // DELETE
    public void deleteIncome(Long id){
        incomeRepository.deleteById(id);
    }
}