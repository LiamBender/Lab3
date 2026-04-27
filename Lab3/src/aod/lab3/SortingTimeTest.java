package aod.lab3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class SortingTimeTest {

	public static void main(String[] args) {

		int[] sizes = {100, 200, 400, 800, 1600};

		randomTests(sizes);
		sortedTests(sizes);
		reversedTests(sizes);
	}

	public static void randomTests(int[] sizes) {
		System.out.println("SLUMPAD LISTA");
		System.out.println("n,bubbel,insertion,merge,quick");

		for (int size : sizes) {
			runOneSize(size, "random");
		}
	}

	public static void sortedTests(int[] sizes) {
		System.out.println("\nSTIGANDE LISTA");
		System.out.println("n,bubbel,insertion,merge,quick");

		for (int size : sizes) {
			runOneSize(size, "sorted");
		}
	}

	public static void reversedTests(int[] sizes) {
		System.out.println("\nFALLANDE LISTA");
		System.out.println("n,bubbel,insertion,merge,quick");

		for (int size : sizes) {
			runOneSize(size, "reversed");
		}
	}

	public static void runOneSize(int size, String type) {

		long bubbel = 0;
		long insertion = 0;
		long merge = 0;
		long quick = 0;

		for (int i = 0; i < 5; i++) {

			SortableLinkedList<Integer> list1 = createList(size, type);
			long start = System.nanoTime();
			list1.bubbelSort();
			long end = System.nanoTime();
			bubbel += end - start;

			SortableLinkedList<Integer> list2 = createList(size, type);
			start = System.nanoTime();
			list2.insertionSort();
			end = System.nanoTime();
			insertion += end - start;

			SortableLinkedList<Integer> list3 = createList(size, type);
			start = System.nanoTime();
			list3.mergeSort();
			end = System.nanoTime();
			merge += end - start;

			SortableLinkedList<Integer> list4 = createList(size, type);
			start = System.nanoTime();
			list4.quickSort();
			end = System.nanoTime();
			quick += end - start;
		}

		System.out.println(size + "," +
				bubbel / 5 + "," +
				insertion / 5 + "," +
				merge / 5 + "," +
				quick / 5);
	}

	public static SortableLinkedList<Integer> createList(int size, String type) {

		ArrayList<Integer> numbers = new ArrayList<>();
		Random random = new Random();

		for (int i = 0; i < size; i++) {
			numbers.add(random.nextInt(10000));
		}

		if (type.equals("sorted")) {
			Collections.sort(numbers);
		}

		if (type.equals("reversed")) {
			Collections.sort(numbers);
			Collections.reverse(numbers);
		}

		SortableLinkedList<Integer> list = new SortableLinkedList<>();

		for (int number : numbers) {
			list.add(number);
		}

		return list;
	}
}