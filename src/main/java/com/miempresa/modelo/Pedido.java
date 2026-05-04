package com.miempresa.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String producto;
    private double precio;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente Cliente;

    // Getters y Setters
    public void setProducto(String producto) { this.producto = producto; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
}