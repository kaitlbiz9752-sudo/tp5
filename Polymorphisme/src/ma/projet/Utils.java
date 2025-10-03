package ma.projet;

import java.util.List;

/**
 * Classe utilitaire pour gérer les listes de Personne.
 */
public class Utils {
    /**
     * Affiche chaque personne dans la liste, qu'il s'agisse d'un Developpeur ou Manager.
     * @param personnes liste de Personne ou sous-classe
     */
    public static void listerPersonnes(List<? extends Personne> personnes) {
        for (Personne p : personnes) {
            p.affiche(); 
        }
    }
}
