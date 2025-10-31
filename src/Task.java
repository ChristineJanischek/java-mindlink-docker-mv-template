package klassen;

/*Deklaration einer Klasse: 
 * Bauplan für viele Objekte*/
class Task
{
	
	/*Deklaration der Attribute: 
	 * Damit wird der Zugriffsmodufikator (private)
	 * Namensraum (Name des Attributs),
	 * der Datentyp (int) festgelegt*/
	private int idT;
	private String taskName;
	
	/*Konstruktor: 
	 * Er ist dazu da Objekte dieser Klasse zu erzeugen.
	 * Der Standard (default) Konstruktor hat keine Parameter und ist leer*/
	public Task(){
		
	}
	
	/*Setter:Mit dem Setter wird ein Wert 
	 * an das aktuelle Objekt der Klasse übermittelt.*/
	
	public void setIdT(int pIdT){
		this.idT = 	pIdT;	
	}
	
	public void setTaskName(String pTaskName){
		this.taskName = pTaskName;
	}
	
	/*Getter: mit dem Getter wird ein Wert aus 
	 * dem aktuellen Objekt der Klasse ermitteln.*/
	
	public int getIdT(){
		return this.idT;
	}
	
	public String getTaskName(){
		return this.taskName;
	}
	
	/*toString(): Ist eine Methode die von Object 
	 * vererbt wird. Alles erbts von Object (API)*/
	
	public String toString(){
		return 	"idT: "+ this.idT +
				"\n" + "taskName: "+ this.taskName;
	}
}
