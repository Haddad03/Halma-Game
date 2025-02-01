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

        // Verifie que le nombre de joueurs est pair et pas plus que 6


        // Lance une exception si le nombre de joueur n'est pas pair
        if (baseSize <= 0) {
            throw new ModelInitializationException("La taille de la base doit être d'au moins 1");
        }

        return new ModelImpl(baseSize, players);

    }
}