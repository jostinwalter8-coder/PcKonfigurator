
import model.Katalog;
import model.Komponente;
import persistence.CsvSpeicher;

public class Main {

    public static void main(String[] args) throws Exception 
    {
        CsvSpeicher speicher = new CsvSpeicher();
        Katalog katalog = speicher.ladeKatalog();
        System.out.println("Alle Bauteile:");
        for (Komponente k : katalog.getAlle()) 
        {
            System.out.println(k.getId() + " " + k.getName() + " " + k.getPreis() + " EUR");
        }

        System.out.println();
        System.out.println("Nur CPUs:");
        for (Komponente k : katalog.getNachTyp("CPU")) 
        {
            System.out.println(k.getId() + " " + k.getName());
        }

        System.out.println();
        Komponente gesucht = katalog.getNachId("GPU1");
        System.out.println("GPU1 ist: " + gesucht.getName());
    }
}