package Decorateur;

import Composant.Boisson;

public class Caramel extends  Decorateur{

    public Caramel(Boisson boisson) {

        super(boisson);
    }

    @Override
    public Double cout() {

        return 0.8+boisson.cout();
    }

    @Override
    public String getDescription() {

        return boisson.getDescription()+" Au Caramel";
    }
}
