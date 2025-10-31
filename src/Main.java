package klassen;

public class Main
{
	//UNIT-Test
	public static void main(String[] args)
	{
		/*UNIT-Test für Task*/
		/*Erzeuge ein Objekt der Klasse: 
		 * Konstruktor aufrufen (new...)*/
		Task myTaskObject = new Task();

		/*Werte übermitteln*/
		myTaskObject.setIdT(1);
		myTaskObject.setTaskName("32+16");
		
		/*Ausgabe des Objekts nutzen 
		 * wir die toString()-Methode*/
		System.out.println(myTaskObject.toString());
		
		/*UNIT-Test für Card*/
		/*Erzeuge ein Objekt der Klasse: 
		 * Konstruktor aufrufen (new...)*/
		Card myCardObject = new Card();

		/*Werte übermitteln*/
		myCardObject.setIdC(1);
		myCardObject.setCardName("1.");
		
		/*Ausgabe des Objekts nutzen 
		 * wir die toString()-Methode*/
		System.out.println(myCardObject.toString());		
		
		/*UNIT-Test für Game*/
		/*Erzeuge ein Objekt der Klasse: 
		 * Konstruktor aufrufen (new...)*/
		Game myGameObject = new Game();

		/*Werte übermitteln*/
		myGameObject.setIdG(1);
		myGameObject.setGameName("");
		
		/*Ausgabe des Objekts nutzen 
		 * wir die toString()-Methode*/
		System.out.println(myCardObject.toString());		
		
		/*UNIT-Test für Player*/
		
		
	}

}
