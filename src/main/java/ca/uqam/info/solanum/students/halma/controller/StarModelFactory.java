package  ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelInitializationException;
import ca.uqam.info.solanum.students.halma.model.ModelImpl;

/**
 * Crée un modèle de jeu Halma en étoile.
 * Cette classe vérifie les paramètres avant d'initialiser un modèle valide.
 */

public class StarModelFactory implements ModelFactory{

    /**
     * Constructeur par défaut du modèle Halma.
     * Permet d'instancier la création de modèles.
     */
    public StarModelFactory() {
        // Constructeur vide par défaut
    }
    /**
     * Crée un modèle de jeu Halma avec les dimensions et joueurs fournis.
     *
     * @param baseSize la taille de la base des joueurs.
     * @param players  les noms des joueurs (minimum 2).
     * @return un modèle de jeu valide.
     * @throws ModelInitializationException si la base est trop petite ou si le nombre de joueurs est incorrect.
     */
    @Override
    public Model createModel(int baseSize, String[] players){

        // Retourne une exception si le nom d'un joueur est null
        if (players == null) {
            throw new ModelInitializationException("Les noms des joueurs ne peut pas être vide.");
        }

        // Lance une exception si le nombre de joueur est inferieur a 2
        if (players.length < 2) {
            throw new ModelInitializationException("Le nombre de joueur doit être d'au moins 2.");
        }

        // Lance une exception si la base est plus petite que 1
        if (baseSize <= 0) {
            throw new ModelInitializationException("La taille de la base doit être d'au moins 1");
        }

        return new ModelImpl(baseSize, players);

    }
}