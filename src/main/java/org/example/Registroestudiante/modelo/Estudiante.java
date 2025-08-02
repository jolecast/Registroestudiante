package org.example.Registroestudiante.modelo;


import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.openxava.annotations.Hidden;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
@Getter
@Setter

public class Estudiante  {

    @Id
    @Hidden
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name = "system-uuid",strategy = "uuid")
    private String id;

    @Column(length = 30, nullable = false, name = "nombre")

    private String nombre;
    @Column(length = 30, nullable = false, name = "apellido")

    private String apellido;

    @Column(length = 30, nullable = false, name = "carrera")

    private String carrera;



}