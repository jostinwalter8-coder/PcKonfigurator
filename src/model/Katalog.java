package model;

import java.util.ArrayList;

/** Enthält alle Bauteile, die man auswählen kann. */
public class Katalog 
{

	private ArrayList<Komponente> komponenten;

	public Katalog(ArrayList<Komponente> komponenten) 
	{
		this.komponenten = komponenten;
	}

	public ArrayList<Komponente> getAlle() 
	{
		return komponenten;
	}

	/** Liefert alle Bauteile eines Typs, zum Beispiel alle CPUs. */
	public ArrayList<Komponente> getNachTyp(String _typ) 
	{
		ArrayList<Komponente> treffer = new ArrayList<>();
		for (Komponente komponente : komponenten) 
		{
			if (komponente.getTyp().equals(_typ)) 
			{
				treffer.add(komponente);
			}
		}
		return treffer;
	}

	/** Sucht ein Bauteil über seine ID, zum Beispiel "CPU1". */
	public Komponente getNachId(String _id) 
	{
		for (Komponente komponente : komponenten) 
		{
			if (komponente.getId().equals(_id)) 
			{
				return komponente;
			}
		}
		throw new IllegalArgumentException("Unbekannte Komponente: " + _id);
	}
}