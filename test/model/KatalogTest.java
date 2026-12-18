package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Prüft das Suchen im Katalog. */
public class KatalogTest 
{

    private Katalog katalog;

    // @BeforeEach läuft vor JEDEM Test, so startet jeder Test mit einem frischen Katalog
    @BeforeEach
    void katalogAnlegen() 
    {
        ArrayList<Komponente> teile = new ArrayList<>();
        teile.add(new Komponente("CPU1", "CPU", "Prozessor A", 180, "AM5", ""));
        teile.add(new Komponente("CPU2", "CPU", "Prozessor B", 140, "LGA1700", ""));
        teile.add(new Komponente("RAM1", "RAM", "16 GB DDR5", 65, "", "DDR5"));
        katalog = new Katalog(teile);
    }

    @Test
    void getNachTypFindetAlleCpus() 
    {
        assertEquals(2, katalog.getNachTyp("CPU").size());
        assertEquals(1, katalog.getNachTyp("RAM").size());
        assertEquals(0, katalog.getNachTyp("GPU").size());
    }

    @Test
    void getNachIdFindetBauteil() 
    {
        assertEquals("Prozessor B", katalog.getNachId("CPU2").getName());
    }

    @Test
    void unbekannteIdWirftFehler()
{
        assertThrows(IllegalArgumentException.class, () -> katalog.getNachId("XYZ"));
    }
}
