package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** Prüft die Regeln im Builder: was darf gebaut werden und was nicht. */
public class PcBuilderTest 
{

    // Testteile, die zusammenpassen (AM5 + DDR5)
    private Komponente cpu = new Komponente("CPU1", "CPU", "Prozessor A", 180, "AM5", "");
    private Komponente mainboard = new Komponente("MB1", "MAINBOARD", "Board AM5", 150, "AM5", "DDR5");
    private Komponente ram = new Komponente("RAM1", "RAM", "16 GB DDR5", 65, "", "DDR5");
    private Komponente gpu = new Komponente("GPU1", "GPU", "Grafikkarte", 280, "", "");
    private Komponente ssd = new Komponente("SSD1", "SSD", "1 TB SSD", 75, "", "");
    private Komponente netzteil = new Komponente("PSU2", "NETZTEIL", "Netzteil 650 W", 95, "", "");

    // Teile, die NICHT passen
    private Komponente cpuIntel = new Komponente("CPU2", "CPU", "Prozessor B", 140, "LGA1700", "");
    private Komponente ramDdr4 = new Komponente("RAM2", "RAM", "16 GB DDR4", 45, "", "DDR4");

    /** Hilfsmethode: ein Builder, bei dem alle Pflichtteile schon gesetzt sind. */
    private PcBuilder vollerBuilder() 
    {
    	PcBuilder builder = new PcBuilder();
    	builder.setName("Test-PC");
    	builder.setCpu(cpu);
    	builder.setMainboard(mainboard);
    	builder.setRam(ram);
    	builder.setSpeicher(ssd);
    	builder.setNetzteil(netzteil);
    	return builder;
    }

    @Test
    void passenderPcWirdGebaut() 
    {
        PcKonfiguration pc = vollerBuilder().setGpu(gpu).build();

        assertEquals("Test-PC", pc.getName());
        assertEquals(6, pc.getKomponenten().size());
        assertEquals(845, pc.getGesamtpreis(), 0.001); // 180+150+65+280+75+95
    }

    @Test
    void pcOhneGrafikkarteIstErlaubt() 
    {
        PcKonfiguration pc = vollerBuilder().build();

        assertNull(pc.getGpu());
        assertEquals(5, pc.getKomponenten().size());
        assertEquals(565, pc.getGesamtpreis(), 0.001);
    }

    @Test
    void falscherSockelWirftFehler() 
    {
        PcBuilder builder = vollerBuilder().setCpu(cpuIntel);

        assertThrows(IllegalStateException.class, () -> builder.build());
    }

    @Test
    void falscherRamTypWirftFehler() 
    {
        PcBuilder builder = vollerBuilder().setRam(ramDdr4);

        assertThrows(IllegalStateException.class, () -> builder.build());
    }

    @Test
    void fehlendesPflichtteilWirftFehler() 
    {
        PcBuilder builder = new PcBuilder().setName("Ohne Teile").setCpu(cpu);

        assertThrows(IllegalStateException.class, () -> builder.build());
    }

    @Test
    void leererNameWirftFehler() 
    {
        PcBuilder builder = vollerBuilder().setName("  ");

        assertThrows(IllegalStateException.class, () -> builder.build());
    }

    @Test
    void nameMitSemikolonWirftFehler() 
    {
        // Ein ; im Namen würde die CSV-Datei kaputt machen
        PcBuilder builder = vollerBuilder().setName("Mein;PC");

        assertThrows(IllegalStateException.class, () -> builder.build());
    }
}
