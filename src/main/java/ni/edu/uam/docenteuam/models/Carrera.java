package ni.edu.uam.docenteuam.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "carreras")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Carrera {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_carrera")
    private Long id;

    @Column(name = "nombre_carrera", nullable = false, length = 100)
    @JsonAlias({"nombre_carrera"})
    private String nombre;

    @Column(name = "descripcion_carrera", nullable = false, length = 250)
    @JsonAlias({"descripcion_carrera"})
    private String descripcion;
}
