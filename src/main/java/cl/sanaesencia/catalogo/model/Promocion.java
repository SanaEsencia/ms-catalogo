package cl.sanaesencia.catalogo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Promocion para atraer pacientes cuando hay poca demanda (tabla "promociones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "promociones")
public class Promocion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El titulo es obligatorio")
    private String titulo;

    @NotBlank(message = "La descripcion es obligatoria")
    private String descripcion;

    // Porcentaje de descuento, por ejemplo 20
    @NotNull(message = "El descuento es obligatorio")
    @Min(value = 1, message = "El descuento debe ser entre 1 y 100")
    @Max(value = 100, message = "El descuento debe ser entre 1 y 100")
    private Integer descuento;

    // A quien va dirigida (igual que en la app)
    @NotBlank(message = "El segmento es obligatorio")
    @Pattern(regexp = "Todos|Inactivos|Nuevos", message = "El segmento debe ser Todos, Inactivos o Nuevos")
    private String segmento;
}