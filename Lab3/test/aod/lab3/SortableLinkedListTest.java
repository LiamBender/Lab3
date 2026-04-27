package aod.lab3;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SortableLinkedListTest {

	@Test
	public void addMethodTestOne() {
		SortableLinkedList<Integer> list = new SortableLinkedList<>();
		list.add(10);
		
		assertEquals(1, list.size());
		assertEquals(10, list.get(0));
	}
	
	@Test
	public void addMethodTestTwo() {
		SortableLinkedList<Integer> list = new SortableLinkedList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		
		assertEquals(3, list.size());
		assertEquals(10, list.get(0));
		assertEquals(20, list.get(1));
		assertEquals(30, list.get(2));
	}
	
	@Test
	public void setMethodTestOne() {
		SortableLinkedList<Integer> list = new SortableLinkedList<>();
		list.add(5);
		list.add(100);
		
		list.set(99, 0);
		
		assertEquals(99, list.get(0));
		assertEquals(100, list.get(1));
	}
	
	@Test
	public void removeMethodTestOne() {
		SortableLinkedList<Integer> list = new SortableLinkedList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		
		list.remove(1);
		
		assertEquals(2, list.size());
		assertEquals(10, list.get(0));
		assertEquals(30, list.get(1));
	}
	
	@Test
	public void clearMethodTestOne() {
		SortableLinkedList<Integer> list = new SortableLinkedList<>();
		list.add(1);
		list.add(2);
		list.add(3);
		
		list.clear();
		
		assertEquals(0, list.size());
	}
	
	@Test
	public void bubbelSortMethodTestOne() {
		SortableLinkedList<Integer> list = new SortableLinkedList<>();
		list.add(5);
		list.add(1);
		list.add(4);
		list.add(2);
		list.add(3);
		
		SortableList<Integer> sorted = list.bubbelSort();
		
		assertEquals(1, sorted.get(0));
		assertEquals(2, sorted.get(1));
		assertEquals(3, sorted.get(2));
		assertEquals(4, sorted.get(3));
		assertEquals(5, sorted.get(4));
	}
	
	@Test
	public void insertionSortMethodTestOne() {
		SortableLinkedList<Integer> list = new SortableLinkedList<>();
		list.add(9);
		list.add(3);
		list.add(7);
		list.add(1);
		list.add(5);
		
		SortableList<Integer> sorted = list.insertionSort();
		
		assertEquals(1, sorted.get(0));
		assertEquals(3, sorted.get(1));
		assertEquals(5, sorted.get(2));
		assertEquals(7, sorted.get(3));
		assertEquals(9, sorted.get(4));
	}
	
	@Test
	public void mergeSortMethodTestOne() {
		SortableLinkedList<Integer> list = new SortableLinkedList<>();
		list.add(20);
		list.add(15);
		list.add(10);
		list.add(5);
		
		SortableList<Integer> sorted = list.mergeSort();
		
		assertEquals(5, sorted.get(0));
		assertEquals(10, sorted.get(1));
		assertEquals(15, sorted.get(2));
		assertEquals(20, sorted.get(3));
	}
	
	@Test
	public void quickSortMethodTestOne() {
		SortableLinkedList<Integer> list = new SortableLinkedList<>();
		list.add(8);
		list.add(2);
		list.add(6);
		list.add(4);
		
		SortableList<Integer> sorted = list.quickSort();
		
		assertEquals(2, sorted.get(0));
		assertEquals(4, sorted.get(1));
		assertEquals(6, sorted.get(2));
		assertEquals(8, sorted.get(3));
	}
	
	@Test
	public void sortMethodOriginalListTestOne() {
		SortableLinkedList<Integer> list = new SortableLinkedList<>();
		list.add(3);
		list.add(1);
		list.add(2);
		
		list.bubbelSort();
		
		assertEquals(3, list.get(0));
		assertEquals(1, list.get(1));
		assertEquals(2, list.get(2));
	}
	
	@Test
	public void stringSortMethodTestOne() {
		SortableLinkedList<String> list = new SortableLinkedList<>();
		list.add("Liam");
		list.add("Bo");
		list.add("Folke");
		
		SortableList<String> sorted = list.mergeSort();
		
		assertEquals("Bo", sorted.get(0));
		assertEquals("Folke", sorted.get(1));
		assertEquals("Liam", sorted.get(2));
	}
	
	@Test
	public void iteratorTestOne() {
		SortableLinkedList<Integer> list = new SortableLinkedList<>();
		list.add(1);
		list.add(2);
		list.add(3);
		
		int sum = 0;
		
		for (int number : list) {
			sum += number;
		}
		
		assertEquals(6, sum);
	}
}