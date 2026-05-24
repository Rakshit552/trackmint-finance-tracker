// package com.trackmint.trackmint.repository;

// import com.trackmint.trackmint.entity.Expense;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.data.repository.query.Param;



// import java.util.List;

// public interface ExpenseRepository extends JpaRepository<Expense, Long> {

//     // ✅ GET ALL EXPENSES FOR A USER
//     List<Expense> findByUserId(Long userId);

//     // ✅ TOTAL EXPENSE FOR DASHBOARD
//     @Query("SELECT e.category, SUM(e.amount) FROM Expense e WHERE e.user.id = :userId GROUP BY e.category")
// List<Object[]> getExpenseCategorySummary(Long userId);
// }


package com.trackmint.trackmint.repository;

import com.trackmint.trackmint.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // USER BASED EXPENSE LIST
    List<Expense> findByUserId(Long userId);

    
    // TOTAL EXPENSE FOR DASHBOARD
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user.id = :userId")
    Double getTotalExpenseByUser(@Param("userId") Long userId);


    // CATEGORY ANALYTICS CHART
    @Query("SELECT e.category, SUM(e.amount) FROM Expense e WHERE e.user.id = :userId GROUP BY e.category")
    List<Object[]> getExpenseCategorySummary(@Param("userId") Long userId);
}