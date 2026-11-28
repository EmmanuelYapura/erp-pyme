package com.pyme.manager.pymemanager.categoria.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

// la clase se toma como una entidad
@Entity
// esto vincula con lo que tenemos en la base de datos
@Table(name = "categorias")
// crea los getters y setters automaticamente
@Getter
@Setter
// se genera un constructor automaticamente sin parametros
@NoArgsConstructor
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // genera el id automaticamente
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(length = 225)
    private String descripcion;

    @Column(nullable = false)
    private Boolean activo = true;

    // Este atributo es unicamente de lectura
    @Column(name = "fecha_creacion", nullable = false, insertable = false, updatable = false)
    private LocalDateTime fechaCreacion;
}
