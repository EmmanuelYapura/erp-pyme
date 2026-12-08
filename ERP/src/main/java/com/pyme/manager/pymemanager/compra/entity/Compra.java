package com.pyme.manager.pymemanager.compra.entity;

import com.pyme.manager.pymemanager.proveedor.entity.Proveedor;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "compras")
@Getter
@Setter
@NoArgsConstructor
public class Compra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // muchas compras -> un proveedor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proveedor_id", nullable = false)
    private Proveedor proveedor;

    @Column(name = "fecha_compra", nullable = false)
    private LocalDateTime fechaCompra = LocalDateTime.now();

    @Column(nullable = false, length = 20)
    private String estado = "PENDIENTE";

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "fecha_creacion", nullable = false, insertable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    // Relación 1 a N con DetalleCompra.
    // CascadeType.PERSIST: al persistir una Compra nueva, se insertan automáticamente todos los detalles asociados en la base de datos.
    // mappedBy indica la relacion que tiene con el atributo compra para no crear otra clave foranea ni otra table intermedia
    @OneToMany(mappedBy = "compra", cascade = CascadeType.PERSIST)
    private List<DetalleCompra> detalles = new ArrayList<>();

    public void agregarDetalle(DetalleCompra detalle){
        detalles.add(detalle);
        detalle.setCompra(this);
    }
}
