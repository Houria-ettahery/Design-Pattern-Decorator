import Composant.Boisson;
import Composant.Expresso;
import Composant.Sumatra;
import Decorateur.Caramel;
import Decorateur.Chocolat;
import Decorateur.Noisette;

import java.io.*;
import java.util.zip.ZipOutputStream;

public class Test {
    public static void main(String[] args) throws IOException {
        Boisson boisson;
        boisson=new Expresso();
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());
        System.out.println("-------------------------");
        boisson=new Chocolat(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());
        System.out.println("-------------------------");
        boisson=new Caramel(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());
        System.out.println("-------------------------");
        boisson=new Chocolat(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());

        boisson=new Chocolat(new Caramel(new Noisette(new Chocolat(new Caramel(new Caramel(new Sumatra()))))));
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());
        //java.io
        //InputStream is=new BufferedReader(new InputStreamReader(new FileReader(new FileReader(""))));
        //ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedInputStream(new FileWriter(String.valueOf(new FileWriter("Fichier.zip")))));


    }
}
