package view;

import java.util.ArrayList;
import model.Komponente;

public class KonsolenView 
{

    public void zeigeMeldung(String text) 
    {
        System.out.println(text);
    }

    public void zeigeFehler(String text) 
    {
        System.out.println("FEHLER: " + text);
    }

    public void zeigeKatalog(ArrayList<Komponente> komponenten) 
    {
        System.out.println();
        for (Komponente k : komponenten) 
        {
            System.out.println(formatiere(k));
        }
    }

  
    private String formatiere(Komponente k) 
    {
        return String.format("%-5s %-25s %8.2f EUR  %s %s", k.getId(), k.getName(), k.getPreis(), k.getSockel(), k.getRamTyp());
    }
}