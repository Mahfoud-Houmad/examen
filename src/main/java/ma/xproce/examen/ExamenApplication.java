package ma.xproce.examen;

import ma.xproce.examen.dao.entities.Action;
import ma.xproce.examen.dao.entities.Organisateur;
import ma.xproce.examen.dao.repositories.ActionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class ExamenApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExamenApplication.class, args);
    }
    @Bean
    CommandLineRunner seedActions(ActionRepository actionRepository) {
        return args -> {

            Action a1 = new Action(1, "Collecte de fonds pour l'éducation",
                    "Une action visant à collecter des fonds pour soutenir l'éducation des enfants défavorisés.",
                    '10th January 2005',
                    5000.0 , "Ouverte");
            Action a2 = new Action(2, "Campagne de sensibilisation à l'environnement",
                    "Une campagne visant à sensibiliser le public à l'importance de la protection de l'environnement.",
                    '15th March 2010',
                    3000.0 , "Fermée");
            Action a3 = new Action(3, "Programme de santé communautaire",
                    "Un programme visant à améliorer la santé des communautés locales grâce à des services médicaux et éducatifs.",
                    '22nd July 2015',
                    8000.0 , "Ouverte");
            Action a4 = new Action()


            actionRepository.saveAll(List.of(
                    a1,a2,a3
            ));
        };
    }
}
