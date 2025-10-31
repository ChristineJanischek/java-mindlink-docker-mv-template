package klassen;

/*Deklaration einer klasse: 
 * Bauplan für viele Objekte*/
public class Card
{
    /*Deklaration der Attribute:
    *Damit wird der Zugriffsmodufikator (private)
    *Namensraum (Name des Attributs),
    *der Datentyp (int) festgelegt */	
	private int idC;
	private String cardName;
	private String cardIcon;
	
	
    /*Konstruktor: Er ist dazu da Objekte dieser Klasse zu erzeugen
    *Der Standard Konstruktor hat keine Parameter und ist leer */
	public Card(){
		
	}
	
	/*Setter: Mit dem Setter wird ein Wert an das aktuelle 
	* Objekt der Klasse übermittelt.*/
	public void setIdC(int pIdC){
		this.idC = pIdC;
	}
	
	public void setCardName(String pCardName){
		this.cardName = pCardName;
	}
	
	public void setICardIcon(String pCardIcon){
		this.cardIcon = pCardIcon;
	}
	
	/*Getter: mit dem Getter wird ein Wert aus 
	* dem aktuellen Objekt der Klasse ermittelt. */
	public int getIdC(){
		return this.idC;
	}
	
	public String getCardName(){
		return this.cardName;
	}
	
	public String getCardIcon(){
		return this.cardIcon;
	}
	
    /*to String(): Ist eine Methode die von 
     * Object Vererbt wird. Alles erbt von Object*/
	public String toString(){
		return 	"idC: "+ this.idC +
				"\n" + "cardName: "+ this.cardName+
				"\n" + "cardIcon: "+ this.cardIcon;
	}
}
