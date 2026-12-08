package com.pyme.manager.pymemanager.compra.entity;

import com.pyme.manager.pymemanager.producto.entity.Producto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
// UniqueConstraint: Define una restricción de unicidad compuesta.
// Indica que la combinacion de compra_id y producto_id debe ser unica
@Table(name = "detalle_compra",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_compra_producto",
                        columnNames = {"compra_id", "producto_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class DetalleCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "compra_id", nullable = false)
    private Compra compra;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @Column(nullable = false, precision = 12, scale = 3)
    private BigDecimal cantidad;

    @Column(name = "costo_unitario", nullable = false, precision = 12, scale = 2)
    private BigDecimal costoUnitario;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;
}
