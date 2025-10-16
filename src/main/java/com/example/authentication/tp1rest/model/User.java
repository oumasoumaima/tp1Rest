package com.example.authentication.tp1rest.model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private int id;
    private String nom;
    private String mail;
}