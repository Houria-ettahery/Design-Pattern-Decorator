package Decorateur;

import Composant.Boisson;

public abstract class Decorateur extends Boisson {
    protected Boisson boisson;

    public Decorateur(Boisson boisson){
        this.boisson=boisson;
    }




}
