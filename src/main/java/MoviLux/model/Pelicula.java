package MoviLux.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Pelicula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String genero;
    private int anio;
}