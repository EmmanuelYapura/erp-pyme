package com.pyme.manager.pymemanager.producto.entity;

import com.pyme.manager.pymemanager.categoria.entity.Categoria;
import com.pyme.manager.pymemanager.unidadMedida.entity.UnidadMedida;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación muchos a uno (muchos productos -> una categoría).
    // LAZY: trae la categoría de la BD solo si se usa, no al listar productos, evita consultas innecesarias
    // JoinColumn(name="columna") Indica qué columna de la tabla productos contiene la clave foránea
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unidad_medida_id", nullable = false)
    private UnidadMedida unidadMedida;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(nullable = false, unique = true, length = 50)
    private String sku;

    // Indica el tipo de dato de la base SQL
    @Column(columnDefinition = "TEXT")
    private String descripcion;

    // precision indica el numero total de numeros, scale la cantidad de decimales
    // BigDecimal permite representar valores decimales con precisión
    @Column(name = "precio_venta", nullable = false, precision = 12, scale = 2)
    private BigDecimal precioVenta;

    @Column(name = "costo_referencia", precision = 12, scale = 2)
    private BigDecimal costoReferencia;

    @Column(name = "stock_actual",nullable = false, precision = 12 , scale = 3)
    private BigDecimal stockActual = BigDecimal.ZERO;

    @Column(name = "stock_minimo", nullable = false, precision = 12, scale = 3)
    private BigDecimal stockMinimo = BigDecimal.ZERO;

    @Column(nullable = false)
    private Boolean activo = true;

    // Este atributo es unicamente de lectura
    @Column(name = "fecha_creacion", nullable = false, insertable = false, updatable = false)
    private LocalDateTime fechaCreacion;
}
