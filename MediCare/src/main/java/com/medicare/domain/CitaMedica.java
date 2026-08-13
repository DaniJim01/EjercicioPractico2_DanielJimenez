package com.medicare.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "cita_medica")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CitaMedica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "paciente_nombre", length = 150)
    private String pacienteNombre;

    @Column(length = 100)
    private String especialidad;

    @Column
    private LocalDate fecha;

    @Column
    private Double costo;

    @Column(nullable = false)
    private Boolean activa = true;
}
