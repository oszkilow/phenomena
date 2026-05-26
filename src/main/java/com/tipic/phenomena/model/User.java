package com.tipic.phenomena.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;
import jakarta.persistence.Table;
import jakarta.persistence.Id;


@Entity
@Data
@Table(name = "users") // "user" es una palabra reservada en muchas BD, mejor usar "users"
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true,nullable=false)
    private String username;

    @Column(nullable =false)
    private String password;
}
