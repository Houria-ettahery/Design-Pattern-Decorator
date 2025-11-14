package Decorateur;

import Composant.Boisson;

public class Chocolat extends  Decorateur{

    public Chocolat(Boisson boisson) {
        super(boisson);
    }

    @Override
    public Double cout() {
        return 1.2+boisson.cout();
    }

    @Override
    public String getDescription() {
        return boisson.getDescription()+" Au Chocolat";
    }
}
