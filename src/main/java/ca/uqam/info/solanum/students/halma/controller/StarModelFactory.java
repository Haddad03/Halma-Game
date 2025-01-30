package  ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.students.halma.model.ModelImpl;


public class StarModelFactory implements ModelFactory{
    @Override
    public Model createModel(int baseSize, String[] players){
        return new ModelImpl(baseSize, players);
    }
}