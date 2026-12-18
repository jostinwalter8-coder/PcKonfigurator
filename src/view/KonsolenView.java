package view;

import java.util.ArrayList;
import java.util.Scanner;
import model.Komponente;
import model.PcKonfiguration;

/** Die Konsolenoberfläche: Nur hier wird etwas eingelesen oder ausgegeben. */
public class KonsolenView{

    private Scanner scanner = new Scanner(System.in);

    public int zeigeHauptmenue() 
    {
        System.out.println();
        System.out.println("===== PC-Konfigurator =====");
        System.out.println("1 - Katalog anzeigen");
        System.out.println("2 - PC selbst zusammenstellen");
        System.out.println("3 - Vorlage: Büro-PC");
        System.out.println("4 - Vorlage: Gaming-PC");
        System.out.println("5 - Aktuellen PC speichern");
        System.out.println("6 - Gespeicherten PC laden");
        System.out.println("0 - Beenden");
        return leseZahl(0, 6);
    }

    public void zeigeKatalog(ArrayList<Komponente> komponenten) 
    {
        System.out.println();
        for (Komponente k : komponenten) 
        {
            System.out.println(formatiere(k));
        }
    }

    /**
     * Zeigt alle Bauteile einer Art zur Auswahl an.
     * Liefert die gewählte Nummer (ab 1). Bei optionalen Teilen ist auch 0 für "keins" erlaubt.
     */
    public int waehleKomponente(String ueberschrift, ArrayList<Komponente> angebot, boolean optional) 
    {
        System.out.println();
        System.out.println("--- " + ueberschrift + " ---");
        for (int i = 0; i < angebot.size(); i++) 
        {
            System.out.println((i + 1) + " - " + formatiere(angebot.get(i)));
        }
        if (optional) 
        {
            System.out.println("0 - keine");
            return leseZahl(0, angebot.size());
        }
        return leseZahl(1, angebot.size());
    }

    /** Liefert die Nummer des gewählten PCs (ab 1) oder 0 für Zurück. */
    public int waehlePc(ArrayList<PcKonfiguration> pcs) 
    {
        System.out.println();
        for (int i = 0; i < pcs.size(); i++) 
        {
            System.out.println((i + 1) + " - " + pcs.get(i).getName());
        }
        System.out.println("0 - Zurück");
        return leseZahl(0, pcs.size());
    }

    public void zeigePc(PcKonfiguration pc) 
    {
        System.out.println();
        System.out.println("PC: " + pc.getName());
        for (Komponente k : pc.getKomponenten()) {
            System.out.println("  " + formatiere(k));
        }
        System.out.printf("  Gesamtpreis: %.2f EUR%n", pc.getGesamtpreis());
    }

    public String leseText(String frage) 
    {
        System.out.print(frage + " ");
        return scanner.nextLine();
    }

    public void zeigeMeldung(String text) 
    {
        System.out.println(text);
    }

    public void zeigeFehler(String text) 
    {
        System.out.println("FEHLER: " + text);
    }

    /** Fragt so lange nach, bis eine Zahl zwischen min und max eingegeben wurde. */
    private int leseZahl(int min, int max) 
    {
        while (true) 
        {
            String eingabe = leseText("Auswahl:");
            try {
                int zahl = Integer.parseInt(eingabe.trim());
                if (zahl >= min && zahl <= max) 
                {
                    return zahl;
                }
            } catch (NumberFormatException e) 
            {
                // keine Zahl eingegeben, unten kommt die Fehlermeldung
            }
            zeigeFehler("Bitte eine Zahl von " + min + " bis " + max + " eingeben.");
        }
    }

    private String formatiere(Komponente k) 
    {
        return String.format("%-5s %-25s %8.2f EUR  %s %s",
                k.getId(), k.getName(), k.getPreis(), k.getSockel(), k.getRamTyp());
    }
}
