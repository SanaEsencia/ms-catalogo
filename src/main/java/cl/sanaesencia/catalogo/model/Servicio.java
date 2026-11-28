package cl.sanaesencia.catalogo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

// Servicio terapeutico del catalogo (tabla "servicios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "servicios")
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "La especialidad es obligatoria")
    private String especialidad;

    @NotBlank(message = "La descripcion es obligatoria")
    private String descripcion;

    @NotNull(message = "La duracion es obligatoria")
    @Min(value = 15, message = "La duracion minima es 15 minutos")
    private Integer duracionMinutos;

    @NotNull(message = "El precio es obligatorio")
    @Min(value = 1, message = "El precio debe ser mayor a 0")
    private Integer precio;

    // Se guarda como texto: PRESENCIAL, ONLINE o AMBAS
    @NotNull(message = "Debe elegir una modalidad")
    @Enumerated(EnumType.STRING)
    private Modalidad modalidad;

    // Ids de los profesionales que atienden el servicio.
    // JPA crea una tabla aparte para guardar esta lista
    @ElementCollection(fetch = FetchType.EAGER)
    private List<Long> terapeutaIds;
}