package ma.xproce.examen.dao.entities;

import jakarta.persistence.*;
import lombok.*;
import ma.xproce.examen.dao.enumeration.donType;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Don {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private Double montant;
    private donType type;


    @ManyToOne
    private Action action;


}
