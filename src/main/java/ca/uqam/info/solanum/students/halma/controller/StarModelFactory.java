package  ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelInitializationException;
import ca.uqam.info.solanum.students.halma.model.ModelImpl;


public class StarModelFactory implements ModelFactory{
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