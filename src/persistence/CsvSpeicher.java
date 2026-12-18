package persistence;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import model.Katalog;
import model.Komponente;
import model.PcBuilder;
import model.PcKonfiguration;

/** Liest den Katalog und speichert/lädt fertige PCs. Alle Dateien sind CSV mit ; als Trennzeichen. */
public class CsvSpeicher {

    private static final String KATALOG_DATEI = "data/komponenten.csv";
    private static final String PC_DATEI = "data/konfigurationen.csv";

    /** Liest alle Bauteile aus komponenten.csv. */
    public Katalog ladeKatalog() throws IOException {
        List<String> zeilen = Files.readAllLines(Path.of(KATALOG_DATEI));
        ArrayList<Komponente> komponenten = new ArrayList<>();

        // Zeile 0 enthält nur die Überschriften, deshalb geht es bei 1 los.
        for (int i = 1; i < zeilen.size(); i++) {
            // Beispiel: CPU1;CPU;Prozessor A;180;AM5;;95
            // Die -1 sorgt dafür, dass auch leere Spalten mitgezählt werden.
            // Die letzte Spalte (Leistung in Watt) wird nicht gebraucht.
            String[] teile = zeilen.get(i).split(";", -1);
            komponenten.add(new Komponente(teile[0], teile[1], teile[2],
                    Double.parseDouble(teile[3]), teile[4], teile[5]));
        }
        return new Katalog(komponenten);
    }

    /**
     * Hängt den PC als neue Zeile an konfigurationen.csv an.
     * Aufbau: Name;CPU;Mainboard;RAM;GPU;Speicher;Netzteil  (ohne GPU bleibt die Spalte leer)
     */
    public void speichere(PcKonfiguration pc) throws IOException {
        String gpuId = "";
        if (pc.getGpu() != null) {
            gpuId = pc.getGpu().getId();
        }
        String zeile = pc.getName() + ";"
                + pc.getCpu().getId() + ";"
                + pc.getMainboard().getId() + ";"
                + pc.getRam().getId() + ";"
                + gpuId + ";"
                + pc.getSpeicher().getId() + ";"
                + pc.getNetzteil().getId()
                + System.lineSeparator();

        Files.writeString(Path.of(PC_DATEI), zeile, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    /** Liest alle gespeicherten PCs. Jeder PC wird mit dem Builder neu gebaut und dabei geprüft. */
    public ArrayList<PcKonfiguration> ladePcs(Katalog katalog) throws IOException {
        ArrayList<PcKonfiguration> pcs = new ArrayList<>();
        if (!Files.exists(Path.of(PC_DATEI))) {
            return pcs; // Es wurde noch nichts gespeichert.
        }

        for (String zeile : Files.readAllLines(Path.of(PC_DATEI))) {
            String[] teile = zeile.split(";", -1);
            PcBuilder builder = new PcBuilder()
                    .setName(teile[0])
                    .setCpu(katalog.getNachId(teile[1]))
                    .setMainboard(katalog.getNachId(teile[2]))
                    .setRam(katalog.getNachId(teile[3]))
                    .setSpeicher(katalog.getNachId(teile[5]))
                    .setNetzteil(katalog.getNachId(teile[6]));
            if (!teile[4].isEmpty()) {
                builder.setGpu(katalog.getNachId(teile[4]));
            }
            pcs.add(builder.build());
        }
        return pcs;
    }
}
