package com.miempresa.main;

import com.miempresa.modelo.*;
import jakarta.persistence.*;
import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("miUnidad");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        // Crear cliente
        Cliente cliente = new Cliente();
        cliente.setNombre("Genesis");
        cliente.setEmail("genesis@gmail.com");

        // Crear pedido
        Pedido pedido = new Pedido();
        pedido.setProducto("Chocobanana");
        pedido.setPrecio(2.50);
        pedido.setCliente(cliente);

        em.persist(cliente);
        em.persist(pedido);

        em.getTransaction().commit();

        // CONSULTA
        List<Cliente> clientes = em.createQuery("SELECT c FROM Cliente c", Cliente.class).getResultList();

        for (Cliente c : clientes) {
            System.out.println("Cliente: " + c.getNombre());
        }

        em.close();
        emf.close();
    }
}