package com.example.giovani.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity // CORREÇÃO #1: anotação @Entity [cite: 4]
public class Cliente {
    @Id // [cite: 5]
    @GeneratedValue(strategy = GenerationType.IDENTITY) // [cite: 6]
    private Long id; // [cite: 7]
    
    @NotBlank(message = "Nome é obrigatório")
    private String nome; // [cite: 8]
    
    @Email(message = "E-mail inválido")
    @NotBlank(message = "E-mail é obrigatório")
    private String email; // [cite: 9]

    public Cliente() {} // [cite: 10]

    public Cliente(Long id, String nome, String email) { // [cite: 12]
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public Long getId() { return id; } // [cite: 18]
    public void setId(Long id) { this.id = id; } // [cite: 21]
    public String getNome() { return nome; } // [cite: 24]
    public void setNome(String nome) { this.nome = nome; } // [cite: 27]
    public String getEmail() { return email; } // [cite: 30]
    public void setEmail(String email) { this.email = email; } // [cite: 33]
}