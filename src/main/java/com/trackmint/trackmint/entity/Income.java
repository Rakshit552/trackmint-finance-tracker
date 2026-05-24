// package com.trackmint.trackmint.entity;

// import jakarta.persistence.*;
// import lombok.Data;

// @Entity
// @Table(name = "income")
// @Data
// public class Income {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     private double amount;

//     private String source;

//     private String description;
// }


package com.trackmint.trackmint.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "income")
@Data
public class Income {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;
    private String source;
    private String description;

     // ADD THIS
    private LocalDateTime date;

    // ADD THIS
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}