package ni.edu.uam.materiasApi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "materias")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_materia")
    private Long id;

    @Column(name = "nombre_materia", nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(name = "descripcion_materia", nullable = false, length = 255)
    private String descripcion;

    @Column(name = "creditos", nullable = false)
    private Integer creditos;
}