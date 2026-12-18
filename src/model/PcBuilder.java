package model;

/**
 * Builder-Pattern, Rolle "Builder": sammelt die Teile Schritt für Schritt
 * und prüft erst beim Bauen, ob alles zusammenpasst.
 */
public class PcBuilder {

    private String name;
    private Komponente cpu;
    private Komponente mainboard;
    private Komponente ram;
    private Komponente gpu;
    private Komponente speicher;
    private Komponente netzteil;

    // Jeder Setter gibt "this" zurück. So kann man die Aufrufe verketten:
    // builder.setCpu(a).setMainboard(b).setRam(c) ...

    public PcBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public PcBuilder setCpu(Komponente cpu) {
        this.cpu = cpu;
        return this;
    }

    public PcBuilder setMainboard(Komponente mainboard) {
        this.mainboard = mainboard;
        return this;
    }

    public PcBuilder setRam(Komponente ram) {
        this.ram = ram;
        return this;
    }

    public PcBuilder setGpu(Komponente gpu) {
        this.gpu = gpu;
        return this;
    }

    public PcBuilder setSpeicher(Komponente speicher) {
        this.speicher = speicher;
        return this;
    }

    public PcBuilder setNetzteil(Komponente netzteil) {
        this.netzteil = netzteil;
        return this;
    }

    /** Prüft alle Regeln und liefert den fertigen PC. */
    public PcKonfiguration build() {
        if (name == null || name.isBlank() || name.contains(";")) {
            throw new IllegalStateException("Der Name darf nicht leer sein und kein ; enthalten.");
        }
        if (cpu == null || mainboard == null || ram == null || speicher == null || netzteil == null) {
            throw new IllegalStateException("Es fehlen Pflichtteile (CPU, Mainboard, RAM, Speicher, Netzteil).");
        }
        if (!cpu.getSockel().equals(mainboard.getSockel())) {
            throw new IllegalStateException("Sockel passt nicht: CPU hat " + cpu.getSockel()
                    + ", Mainboard hat " + mainboard.getSockel() + ".");
        }
        if (!ram.getRamTyp().equals(mainboard.getRamTyp())) {
            throw new IllegalStateException("RAM passt nicht: RAM ist " + ram.getRamTyp()
                    + ", Mainboard braucht " + mainboard.getRamTyp() + ".");
        }
        return new PcKonfiguration(name, cpu, mainboard, ram, gpu, speicher, netzteil);
    }
}
