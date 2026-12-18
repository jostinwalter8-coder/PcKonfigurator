package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Katalog;
import model.PcBuilder;
import model.PcKonfiguration;

/**
 * Prüft das Lesen und Schreiben der CSV-Dateien.
 * Der Test benutzt die echte Datei data/konfigurationen.csv. Damit deine gespeicherten PCs
 * nicht verloren gehen, wird die Datei vorher gesichert und danach wiederhergestellt.
 */
public class CsvSpeicherTest {

    private static final Path PC_DATEI = Path.of("data/konfigurationen.csv");

    private CsvSpeicher speicher = new CsvSpeicher();
    private String sicherung; // Inhalt der Datei vor dem Test (null = Datei gab es nicht)

    @BeforeEach
    void dateiSichern() throws IOException {
        if (Files.exists(PC_DATEI)) {
            sicherung = Files.readString(PC_DATEI);
            Files.delete(PC_DATEI);
        }
    }

    @AfterEach
    void dateiWiederherstellen() throws IOException {
        Files.deleteIfExists(PC_DATEI);
        if (sicherung != null) {
            Files.writeString(PC_DATEI, sicherung);
        }
    }

    @Test
    void katalogWirdGeladen() throws IOException {
        Katalog katalog = speicher.ladeKatalog();

        assertEquals(10, katalog.getAlle().size());
        assertEquals(2, katalog.getNachTyp("CPU").size());
        assertEquals(180, katalog.getNachId("CPU1").getPreis(), 0.001);
    }

    @Test
    void ohneDateiGibtEsKeinePcs() throws IOException {
        Katalog katalog = speicher.ladeKatalog();

        assertEquals(0, speicher.ladePcs(katalog).size());
    }

    @Test
    void gespeicherterPcWirdWiederGeladen() throws IOException {
        Katalog katalog = speicher.ladeKatalog();
        PcKonfiguration pc = new PcBuilder()
                .setName("Büro-PC")
                .setCpu(katalog.getNachId("CPU2"))
                .setMainboard(katalog.getNachId("MB2"))
                .setRam(katalog.getNachId("RAM2"))
                .setSpeicher(katalog.getNachId("SSD1"))
                .setNetzteil(katalog.getNachId("PSU1"))
                .build();

        speicher.speichere(pc);
        ArrayList<PcKonfiguration> geladen = speicher.ladePcs(katalog);

        assertEquals(1, geladen.size());
        assertEquals("Büro-PC", geladen.get(0).getName());
        assertNull(geladen.get(0).getGpu()); // leere GPU-Spalte bleibt leer
        assertEquals(pc.getGesamtpreis(), geladen.get(0).getGesamtpreis(), 0.001);
    }
}
