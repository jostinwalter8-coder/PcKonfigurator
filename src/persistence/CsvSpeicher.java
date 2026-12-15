package persistence;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import model.Katalog;
import model.Komponente;

public class CsvSpeicher 
{

    private static final String KATALOG_DATEI = "data/komponenten.csv";

    public Katalog ladeKatalog() throws IOException 
    {
        List<String> zeilen = Files.readAllLines(Path.of(KATALOG_DATEI));
        ArrayList<Komponente> komponenten = new ArrayList<>();

        for (int i = 1; i < zeilen.size(); i++) 
        {
            
            String[] teile = zeilen.get(i).split(";", -1);
            komponenten.add(new Komponente(teile[0], teile[1], teile[2], Double.parseDouble(teile[3]), teile[4], teile[5]));
        }
        return new Katalog(komponenten);
    }
}