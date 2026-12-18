package model;

/** Builder-Pattern, Rolle "Director": kennt die Baupläne der fertigen Vorlagen. */
public class PcDirector 
{

    private Katalog katalog;

    public PcDirector(Katalog katalog) 
   {
        this.katalog = katalog;
    }

    public PcKonfiguration baueBueroPc(PcBuilder builder)
{
        return builder.setName("Büro-PC")
                .setCpu(katalog.getNachId("CPU2"))
                .setMainboard(katalog.getNachId("MB2"))
                .setRam(katalog.getNachId("RAM2"))
                .setSpeicher(katalog.getNachId("SSD1"))
                .setNetzteil(katalog.getNachId("PSU1"))
                .build();
    }

    public PcKonfiguration baueGamingPc(PcBuilder builder) 
    {
        return builder.setName("Gaming-PC")
                .setCpu(katalog.getNachId("CPU1"))
                .setMainboard(katalog.getNachId("MB1"))
                .setRam(katalog.getNachId("RAM1"))
                .setGpu(katalog.getNachId("GPU1"))
                .setSpeicher(katalog.getNachId("SSD1"))
                .setNetzteil(katalog.getNachId("PSU2"))
                .build();
    }
}
