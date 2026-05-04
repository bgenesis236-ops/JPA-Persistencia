package com.miempresa.modelo;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "Clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private String email;

    @OneToMany(mappedBy = "Cliente", cascade = CascadeType.ALL)
    private List<Pedido> Pedidos;

    // Getters y Setters
    public int getId() { return id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}