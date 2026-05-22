package aod.lab3;

/**
 * Node som skall användas för den länkade listan
 * 
 * Varje node sparar ett data element och en referens till nästa node
 *
 * @author Liam Bendiksen
 * @version 2026-04-12
 */

public class Node<NT> {
	
	// Instansvariabler
	private NT element;
	private Node<NT> next;
	
	// Konstruktor
	/**
	 * Skapar en ny nod med ett specifikt element
	 * 
	 * @param element är själva elementet som skall lagras i noden
	 */
	public Node(NT element) {
		this.element = element;
		this.next = null;
	}
	
	// Getter
	/**
	 * Returnerar elementet i noden
	 * 
	 * @return elementet i noden
	 */
	public NT getElement() {
		return element;
	}
	
	/**
	 * Returnerar nästa nod
	 * 
	 * @return nästa noden
	 */
	public Node<NT> getNext() {
		return next;
	}
	
	// Setter
	/**
	 * Ändrar elementet i noden
	 * 
	 * @param element det nya elementet
	 */
	public void setElement(NT element) {
		this.element = element;
	}
	
	/**
	 * Sätter referensen till nästa nod
	 * 
	 * @param next nästa nod
	 */
	public void setNext(Node<NT> next) {
		this.next = next;
	}
	
	

}
