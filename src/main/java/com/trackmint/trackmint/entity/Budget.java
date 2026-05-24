package com.trackmint.trackmint.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "budget")
@Data
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;

    private String month;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
