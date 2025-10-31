package klassen;
/*Deklaration einer klasse: 
 * Bauplan für viele Objekte*/
public class Game
{
    /*Deklaration der Attribute:
    *Damit wird der Zugriffsmodufikator (private)
    *Namensraum (Name des Attributs),
    *der Datentyp (int) festgelegt */	
	private int idG;
	private String gameName;
	
	
    /*Konstruktor: Er ist dazu da Objekte dieser Klasse zu erzeugen
    *Der Standard Konstruktor hat keine Parameter und ist leer */
	public Game(){
		
	}
	
	/*Setter: Mit dem Setter wird ein Wert an das aktuelle 
	* Objekt der Klasse übermittelt.*/
	public void setIdG(int pIdG){
		this.idG = 	pIdG;	
	}
	
	public void setGameName(String pGameName){
		this.gameName = pGameName;
	}
	
	/*Getter: mit dem Getter wird ein Wert aus 
	* dem aktuellen Objekt der Klasse ermittelt. */
	
	public int getIdG(){
		return this.idG;
	}
	
	public String getGameName(){
		return this.gameName;
	}
    /*to String(): Ist eine Methode die von 
     * Object Vererbt wird. Alles erbt von Object*/

}
