package com.dulceantojo.pasteleria.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class Prueba {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String password = "Admin123*";

        String hash = "$2a$10$n8sjiMx4SRZUkcCWkrbhhegdzTNVeLbYWmAwcQ6n4Cz.9QoBdOdca";

        System.out.println(encoder.matches(password, hash));
    }
}