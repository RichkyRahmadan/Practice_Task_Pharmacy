package com.tugas5.apotek.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data 
@Table(name = "users") 
public class Login {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String username;
    private String password;
}