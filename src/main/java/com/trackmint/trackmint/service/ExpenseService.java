// package com.trackmint.trackmint.service;

// import com.trackmint.trackmint.entity.Expense;
// import com.trackmint.trackmint.repository.ExpenseRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.util.List;

// @Service
// public class ExpenseService {

//     @Autowired
//     private ExpenseRepository expenseRepository;

//     // Add Expense
//     public Expense addExpense(Expense expense){
//         return expenseRepository.save(expense);
//     }

//     // Get All Expense
//     public List<Expense> getAllExpense(){
//         return expenseRepository.findAll();
//     }

//     // Delete Expense
//     public void deleteExpense(Long id){
//         expenseRepository.deleteById(id);
//     }
// }


package com.trackmint.trackmint.service;

import com.trackmint.trackmint.entity.Expense;
import com.trackmint.trackmint.entity.User;
import com.trackmint.trackmint.repository.ExpenseRepository;
import com.trackmint.trackmint.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ ADD EXPENSE WITH USER
    public Expense addExpense(Expense expense, Long userId){

        User user = userRepository.findById(userId).orElse(null);

        if(user != null){
            expense.setUser(user);
        }

        expense.setDate(LocalDateTime.now());

        

        return expenseRepository.save(expense);
    }

    // ✅ GET USER EXPENSES
    public List<Expense> getExpenseByUser(Long userId){
        return expenseRepository.findByUserId(userId);
    }

    // DELETE
    public void deleteExpense(Long id){
        expenseRepository.deleteById(id);
    }

    public List<Object[]> getCategorySummary(Long userId){
    return expenseRepository.getExpenseCategorySummary(userId);
}
}