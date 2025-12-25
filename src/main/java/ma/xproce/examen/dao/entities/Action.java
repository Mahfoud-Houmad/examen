package ma.xproce.examen.dao.entities;

import jakarta.persistence.*;
import lombok.*;
import ma.xproce.examen.dao.enumeration.actionEtat;

import java.time.LocalDate;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Action {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String description;
    private String dateCreation;
    private Double montantAcollecter;
    private actionEtat etat;

    @OneToMany(mappedBy = "action")
    private List<Don> dons;

    @ManyToOne
    private Organisateur organisateur;

}
