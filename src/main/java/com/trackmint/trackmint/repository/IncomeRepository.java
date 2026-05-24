// 
package com.trackmint.trackmint.repository;

import com.trackmint.trackmint.entity.Income;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IncomeRepository extends JpaRepository<Income, Long> {

    // 🔥 USER BASED DATA
    List<Income> findByUserId(Long userId);

    @Query("SELECT SUM(i.amount) FROM Income i WHERE i.user.id = :userId")
Double getTotalIncomeByUser(@Param("userId") Long userId);
}