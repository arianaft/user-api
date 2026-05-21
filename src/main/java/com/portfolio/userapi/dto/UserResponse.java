package com.portfolio.userapi.dto;

public class UserResponse {

    private Long id;
    private String nombre;
    private String email;
    private int edad;

    public UserResponse(Long id, String nombre, String email, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.edad = edad;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public int getEdad() { return edad; }
}
