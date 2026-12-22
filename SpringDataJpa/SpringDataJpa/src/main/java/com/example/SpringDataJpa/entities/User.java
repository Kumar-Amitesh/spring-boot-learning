package com.example.SpringDataJpa.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// Entities deals with tables
@Entity
@Table(name = "users")  // to give table name or table will automatically be created using class name, also can set check or unique constraint and indexes
@Getter // generate getters for a class - Lombok
@Setter // generate setters for a class - Lombok
public class User {

    @Id // to make this primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) //it will generate values for this key automatically
    private Long id;

    private String name;
    private String email;
}
