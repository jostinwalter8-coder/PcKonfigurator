package model;

import java.util.ArrayList;

/**
 * Builder-Pattern, Rolle "Produkt": der fertige PC.
 * Der Konstruktor hat kein "public". Deshalb kann nur der Builder (im selben Package) einen PC erzeugen.
 */
public class PcKonfiguration 
{

    private String name;
    private Komponente cpu;
    private Komponente mainboard;
    private Komponente ram;
    private Komponente gpu;       // optional, kann null sein
    private Komponente speicher;
    private Komponente netzteil;

    PcKonfiguration(String name, Komponente cpu, Komponente mainboard, Komponente ram, Komponente gpu, Komponente speicher, Komponente netzteil) 
    {
        this.name = name;
        this.cpu = cpu;
        this.mainboard = mainboard;
        this.ram = ram;
        this.gpu = gpu;
        this.speicher = speicher;
        this.netzteil = netzteil;
    }

    /** Alle eingebauten Teile in einer Liste (ohne GPU, wenn keine gewählt wurde). */
    public ArrayList<Komponente> getKomponenten() 
    {
        ArrayList<Komponente> liste = new ArrayList<>();
        liste.add(cpu);
        liste.add(mainboard);
        liste.add(ram);
        if (gpu != null) 
        {
            liste.add(gpu);
        }
        liste.add(speicher);
        liste.add(netzteil);
        return liste;
    }

    public double getGesamtpreis() 
    {
        double summe = 0;
        for (Komponente k : getKomponenten()) 
        {
            summe = summe + k.getPreis();
        }
        return summe;
    }

    public String getName() 
    {
        return name;
    }

    public Komponente getCpu() 
    {
        return cpu;
    }

    public Komponente getMainboard() 
    {
        return mainboard;
    }

    public Komponente getRam() 
    {
        return ram;
    }

    public Komponente getGpu() 
    {
        return gpu;
    }

    public Komponente getSpeicher() 
    {
        return speicher;
    }

    public Komponente getNetzteil() 
   {
        return netzteil;
    }
}
