package model;

public class Komponente 
{
	private String _id;
	private String _typ; // CPU , Mainboard , RAM , GPU , SSD , Netzteil
	private String _name;
	private Double _preis;
	private String _sockel; // CPU , Mainboard
	private String _ramTyp; // Mainboard , RAM
	
	public Komponente(String _id, String _typ, String _name, Double _preis, String _sockel, String _ramTyp) 
	{
this._id = _id;
this._typ = _typ;
this._name = _name;
this._preis = _preis;
this._sockel = _sockel;
this._ramTyp = _ramTyp;
	}
	
	public String getId() 
	{
		return _id; 
	}
	
	public String getTyp()
	{
		return _typ;
	}
	
	public String getName()
	{
		return _name;
	}
	public Double getPreis()
	{
		return _preis;
	}
	public String getSockel()
	{
		return _sockel;
	}
	public String getrRamTyp()
	{
		return _ramTyp;
	}
	
}