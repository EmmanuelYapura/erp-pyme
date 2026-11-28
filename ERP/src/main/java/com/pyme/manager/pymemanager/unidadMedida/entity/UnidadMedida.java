package com.pyme.manager.pymemanager.unidadMedida.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "unidades_medida")
@Getter
@Setter
@NoArgsConstructor
public class UnidadMedida {
    
    private Long id;
    private String nombre;
    private String abreviatura;
    private boolean activo = true;
    private Producto producto;
}
