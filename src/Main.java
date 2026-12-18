import controller.KonfiguratorController;
import java.io.IOException;
import model.Katalog;
import persistence.CsvSpeicher;
import view.KonsolenView;

/** Startpunkt: erzeugt Model, View und Controller und verbindet sie miteinander. */
public class Main 
{

    public static void main(String[] args) 
    {
        KonsolenView view = new KonsolenView();
        try 
        {
            CsvSpeicher speicher = new CsvSpeicher();
            Katalog katalog = speicher.ladeKatalog();
            KonfiguratorController controller = new KonfiguratorController(katalog, speicher, view);
            controller.starte();
        } catch (IOException e) 
        {
            view.zeigeFehler("Katalog konnte nicht geladen werden: " + e.getMessage());
        }
    }
}
