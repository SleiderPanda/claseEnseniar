package com.example.claseEnsenar.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ProductosReales")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProducto;

    @Column(length = 100, nullable = false, unique = true)
    private String nombreProducto;

    @Column(length = 500)
    private String descripcionProducto;

    @Column(nullable = false)
    private Integer stockProducto;

    @Column(nullable = false)
    private Double precioProducto;
}
