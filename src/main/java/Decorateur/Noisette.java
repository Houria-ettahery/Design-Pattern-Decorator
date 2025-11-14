package Decorateur;

import Composant.Boisson;

public class Noisette extends  Decorateur{

    public Noisette(Boisson boisson) {

        super(boisson);
    }

    @Override
    public Double cout() {
        return 0.5+boisson.cout();
    }

    @Override
    public String getDescription() {

        return boisson.getDescription()+" Au Noisette";
    }
}
