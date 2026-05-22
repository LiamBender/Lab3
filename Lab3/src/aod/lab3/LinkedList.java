package aod.lab3;

import java.util.Iterator;

/**
 * Bara en länkadlista som jag själv har skapat
 * 
 * Själva listan som kopplar ihop noderna och implementerar interfacet
 *
 * @author Liam Bendiksen
 * @version 2026-04-27
 */

public class LinkedList<T> implements List<T> {
	// Instansvariabler
	private Node<T> head;
	private int size;
	
	// Konstruktor
	public LinkedList() {
		head = null;
		size = 0;
	}
	
	// Metoder
	
	/**
	 * Returnerar antalet element i listan
	 * 
	 * @return antalet element i listan
	 */
	@Override
	public int size() {
		return size;
	}
	
	/**
	 * Rensar bort alla element från listan
	 * <p>
	 * Efter att anropet är listan helt tom.
	 * </p>
	 */
	@Override
	public void clear() {
		head = null;
		size = 0;
	}
	
	/**
	 * Hämtar elementet på ett specifikt index
	 * 
	 * @param index positionen för själva elementet
	 * @return elementet som på angivet specifikt index
	 * @throws IndexOutOfBoundsException om index är utanför listans kriterier/gränser
	 */
	@Override
	public T get(int index) {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException();
		}
		
		Node<T> currentNode = head;
		
		for (int i = 0; i < index; i++) {
			currentNode = currentNode.getNext();
		}
		
		return currentNode.getElement();
	}
	
	/**
	 * Ersätter elementet på ett specifikt index med helt ny data
	 * 
	 * @param data det nya elementet
	 * @param index positionen där elementet skall ersättas
	 * @throws IndexOutOfBoundsException om index befinner sig utanför listans gränser
	 */
	@Override
	public void set(T data, int index) {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException();
		}
		
		Node<T> currentNode = head;
		
		for (int i = 0; i < index; i++) {
			currentNode = currentNode.getNext();
		}
		
		currentNode.setElement(data);
	}
	
	/**
	 * Lägger till ett element sist i listan
	 * 
	 * @param data elementet som skall läggas till
	 */
	@Override
	public void add(T data) {
		add(data, size); // Lägger till datan på sista platsen
	}
	
	
	/**
	 * Lägger till ett element på ett specifikt index
	 * 
	 * @param data elementet som skall läggas till
	 * @param index positionen där elementet skall placeras
	 * @throws IndexOutOfBoundsException om index befinner sig utanför listans gränser
	 */
	@Override 
	public void add(T data, int index) {
		if (index < 0 || index > size) {
			throw new IndexOutOfBoundsException();
		}
		
		Node<T> node = new Node<>(data);
		
		if (index == 0) {
			node.setNext(head);
			head = node;
		} else {
			Node<T> currentNode = head;
			
			for (int i = 0; i < index - 1; i++) {
				currentNode = currentNode.getNext();
			}
			
			node.setNext(currentNode.getNext());
			currentNode.setNext(node);
		}
		
		size++;
	}
	
	// CodeGrade verkar inte acceptera @Override här av någon anledning
	/**
	 * Tar bort det sista elementet i listan
	 * 
	 * @throws IndexOutOfBoundsException om listan är helt tom
	 */
	public void remove() {
		if (size == 0) {
			throw new IndexOutOfBoundsException();
		}
		remove(size - 1);
	}
	
	/**
	 * Tar bort elementet på ett specifikt index
	 * 
	 * @param index positionen för elementet som skall tas bort
	 * @throws IndexOutOfBoundsException om index befinner sig utanför listans gränser
	 */
	@Override
	public void remove(int index) {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException();
		}
		
		if (index == 0) {
			head = head.getNext();
		} else {
			Node<T> currentNode = head;
			
			for (int i = 0; i < index - 1; i++) {
				currentNode = currentNode.getNext();
			}
			
			currentNode.setNext(currentNode.getNext().getNext());
		}
		
		size--;
	}
	
	/**
	 * Returnerar en iterator för listan att använda
	 * 
	 * @return en iterator över listans alla element
	 */
	@Override
	public Iterator<T> iterator() {
		return new LinkedListIterator();
	}

	/**
	 * Iterator för den länkade listan 
	 */
	private class LinkedListIterator implements Iterator<T> {

		private Node<T> currentNode = head;

		/**
		 * Kontrollerar ifall det finns fler element i iterationen
		 */
		@Override
		public boolean hasNext() {
			return currentNode != null;
		}

		/**
		 * Returnerar nästa element i iterationen
		 * 
		 * @return nästa element
		 */
		@Override
		public T next() {
			T element = currentNode.getElement();
			currentNode = currentNode.getNext();
			return element;
		}
	}

}
