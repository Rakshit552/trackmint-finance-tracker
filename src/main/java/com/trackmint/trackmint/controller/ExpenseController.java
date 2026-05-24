// package com.trackmint.trackmint.controller;

// import com.trackmint.trackmint.entity.Expense;
// import com.trackmint.trackmint.repository.ExpenseRepository;
// import com.trackmint.trackmint.service.ExpenseService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/expense")
// @CrossOrigin("*")
// public class ExpenseController {

//     @Autowired
//     private ExpenseService expenseService;

//     @Autowired
//     private ExpenseRepository expenseRepository;

//     // Add Expense
//     @PostMapping("/add")
//     public Expense addExpense(@RequestBody Expense expense){
//         return expenseService.addExpense(expense);
//     }

//     // Get All Expense
//     @GetMapping("/all")
//     public List<Expense> getAllExpense(){
//         return expenseService.getAllExpense();
//     }

//     // Delete Expense
//     @DeleteMapping("/delete/{id}")
//     public void deleteExpense(@PathVariable Long id){
//         expenseService.deleteExpense(id);
//     }

//     @GetMapping("/search/{category}")
//     public List<Expense> searchExpense(@PathVariable String category){
//         return expenseRepository.findByCategoryContaining(category);
//     }
// }


package com.trackmint.trackmint.controller;

import com.trackmint.trackmint.entity.Expense;
import com.trackmint.trackmint.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expense")
@CrossOrigin("*")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    // ✅ ADD EXPENSE WITH USER
    @PostMapping("/add/{userId}")
    public Expense addExpense(@RequestBody Expense expense,
                              @PathVariable Long userId){
        return expenseService.addExpense(expense, userId);
    }

    // ✅ GET USER EXPENSES
    @GetMapping("/all/{userId}")
    public List<Expense> getAllExpense(@PathVariable Long userId){
        return expenseService.getExpenseByUser(userId);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public void deleteExpense(@PathVariable Long id){
        expenseService.deleteExpense(id);
    }

    @GetMapping("/category-summary/{userId}")
public List<Object[]> getCategorySummary(@PathVariable Long userId){
    return expenseService.getCategorySummary(userId);
}
}