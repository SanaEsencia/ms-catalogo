package cl.sanaesencia.catalogo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Profesional del centro (tabla "terapeutas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "terapeutas")
public class Terapeuta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "La especialidad es obligatoria")
    private String especialidad;

    private String descripcion;

    @NotNull(message = "Debe elegir una modalidad")
    @Enumerated(EnumType.STRING)
    private Modalidad modalidad;

    // false si el profesional no tiene horas disponibles
    private Boolean agendaDisponible;
}