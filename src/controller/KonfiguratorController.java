package controller;

import java.io.IOException;
import java.util.ArrayList;
import model.Katalog;
import model.Komponente;
import model.PcBuilder;
import model.PcDirector;
import model.PcKonfiguration;
import persistence.CsvSpeicher;
import view.KonsolenView;

/** Verbindet View und Model: nimmt die Auswahl entgegen, ruft das Model auf, lässt die View anzeigen. */
public class KonfiguratorController 
{

    private Katalog katalog;
    private CsvSpeicher speicher;
    private KonsolenView view;
    private PcDirector director;
    private PcKonfiguration aktuellerPc; // null, solange noch kein PC da ist

    public KonfiguratorController(Katalog katalog, CsvSpeicher speicher, KonsolenView view) 
    {
        this.katalog = katalog;
        this.speicher = speicher;
        this.view = view;
        this.director = new PcDirector(katalog);
    }

    public void starte() 
    {
        int auswahl = view.zeigeHauptmenue();
        while (auswahl != 0) 
        {
            try {
                switch (auswahl) 
                {
                    case 1:
                        view.zeigeKatalog(katalog.getAlle());
                        break;
                    case 2:
                        stelleZusammen();
                        break;
                    case 3:
                        aktuellerPc = director.baueBueroPc(new PcBuilder());
                        view.zeigePc(aktuellerPc);
                        break;
                    case 4:
                        aktuellerPc = director.baueGamingPc(new PcBuilder());
                        view.zeigePc(aktuellerPc);
                        break;
                    case 5:
                        speichere();
                        break;
                    case 6:
                        lade();
                        break;
                }
            } catch (Exception e) 
            {
                // Fehler aus Model oder Speicher (z. B. Sockel passt nicht) werden hier angezeigt.
                view.zeigeFehler(e.getMessage());
            }
            auswahl = view.zeigeHauptmenue();
        }
        view.zeigeMeldung("Auf Wiedersehen!");
    }

    /** Fragt die Teile nacheinander ab und gibt sie Schritt für Schritt an den Builder. */
    private void stelleZusammen() 
    {
        PcBuilder builder = new PcBuilder();
        builder.setCpu(waehle("CPU", "CPU", false));
        builder.setMainboard(waehle("MAINBOARD", "Mainboard", false));
        builder.setRam(waehle("RAM", "RAM", false));
        builder.setGpu(waehle("GPU", "Grafikkarte (optional)", true));
        builder.setSpeicher(waehle("SSD", "Speicher", false));
        builder.setNetzteil(waehle("NETZTEIL", "Netzteil", false));
        builder.setName(view.leseText("Name für diesen PC:"));

        aktuellerPc = builder.build(); // prüft Sockel und RAM-Typ
        view.zeigePc(aktuellerPc);
    }

    /** Lässt ein Bauteil auswählen. Liefert null, wenn bei einem optionalen Teil "keine" gewählt wurde. */
    private Komponente waehle(String typ, String ueberschrift, boolean optional) 
    {
        ArrayList<Komponente> angebot = katalog.getNachTyp(typ);
        int nummer = view.waehleKomponente(ueberschrift, angebot, optional);
        if (nummer == 0) 
        {
            return null;
        }
        return angebot.get(nummer - 1);
    }

    private void speichere() throws IOException 
    {
        if (aktuellerPc == null) 
        {
            view.zeigeMeldung("Es ist noch kein PC da.");
            return;
        }
        speicher.speichere(aktuellerPc);
        view.zeigeMeldung(aktuellerPc.getName() + " wurde gespeichert.");
    }

    private void lade() throws IOException 
    {
        ArrayList<PcKonfiguration> pcs = speicher.ladePcs(katalog);
        if (pcs.isEmpty()) 
        {
            view.zeigeMeldung("Es sind noch keine PCs gespeichert.");
            return;
        }
        int nummer = view.waehlePc(pcs);
        if (nummer > 0) 
        {
            aktuellerPc = pcs.get(nummer - 1);
            view.zeigePc(aktuellerPc);
        }
    }
}
