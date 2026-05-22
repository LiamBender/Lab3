package aod.lab3;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * 
 * En sorterbar länkad lista
 * 
 * @param <T> typen av element som lagras i listan
 *
 * @author Liam Bendiksen
 * @version 2026-04-27
 */

public class SortableLinkedList<T extends Comparable<? super T>> implements SortableList<T> {

	private List<T> storage;

	/**
	 * Skapar en tom sorterbar länkad lista
	 */
	public SortableLinkedList() {
		storage = new LinkedList<>();
	}

	@Override
	public void add(T data, int index) {
		storage.add(data, index);
	}

	@Override
	public void add(T data) {
		storage.add(data);
	}

	@Override
	public T get(int index) {
		return storage.get(index);
	}

	@Override
	public void set(T data, int index) {
		storage.set(data, index);
	}

	@Override
	public void remove() {
		storage.remove();
	}

	@Override
	public void remove(int index) {
		storage.remove(index);
	}

	@Override
	public int size() {
		return storage.size();
	}

	@Override
	public void clear() {
		storage.clear();
	}

	@Override
	public Iterator<T> iterator() {
		return storage.iterator();
	}

	/**
	 * Sorterar själva listan med bubble sort
	 * 
	 * @return en ny sorterbar lista med elementen i sorterad ordning
	 */
	@Override
	public SortableList<T> bubbelSort() {
		ArrayList<T> copy = toArrayList();

		for (int i = 0; i < copy.size() - 1; i++) {
			for (int j = 0; j < copy.size() - 1 - i; j++) {
				if (copy.get(j).compareTo(copy.get(j + 1)) > 0) {
					swap(copy, j, j + 1);
				}
			}
		}

		return toSortableList(copy);
	}

	/**
	 * Sorterar listan med insertion sort
	 * 
	 * @return en ny sorterbar lista med elementen i sorterad ordning
	 */
	@Override
	public SortableList<T> insertionSort() {
		ArrayList<T> copy = toArrayList();

		for (int i = 1; i < copy.size(); i++) {
			T current = copy.get(i);
			int j = i - 1;

			while (j >= 0 && copy.get(j).compareTo(current) > 0) {
				copy.set(j + 1, copy.get(j));
				j--;
			}

			copy.set(j + 1, current);
		}

		return toSortableList(copy);
	}

	/**
	 * Sorterar listan med merge sort
	 * 
	 * @return en ny sorterbar lista med elementen i sorterad ordning
	 */
	@Override
	public SortableList<T> mergeSort() {
		ArrayList<T> copy = toArrayList();
		copy = mergeSort(copy);
		return toSortableList(copy);
	}

	/**
	 * Delar upp och sorterar listan på ett rekursivt sätt med merge sort
	 * 
	 * @param list listan som skall sorteras
	 * @return den sorterade listan
	 */
	private ArrayList<T> mergeSort(ArrayList<T> list) {
		if (list.size() <= 1) {
			return list;
		}

		int middle = list.size() / 2;

		ArrayList<T> left = new ArrayList<>();
		ArrayList<T> right = new ArrayList<>();

		for (int i = 0; i < middle; i++) {
			left.add(list.get(i));
		}

		for (int i = middle; i < list.size(); i++) {
			right.add(list.get(i));
		}

		left = mergeSort(left);
		right = mergeSort(right);

		return merge(left, right);
	}

	
	/**
	 * Slår ihop två sorterade listor till en gemensam sorterad lista
	 * 
	 * @param left listan som skall sorteras
	 * @param right listan som är sorterad
	 * @return den sammanslagna sorterade listan
	 */
	private ArrayList<T> merge(ArrayList<T> left, ArrayList<T> right) {
		ArrayList<T> result = new ArrayList<>();

		int i = 0;
		int j = 0;

		while (i < left.size() && j < right.size()) {
			if (left.get(i).compareTo(right.get(j)) <= 0) {
				result.add(left.get(i));
				i++;
			} else {
				result.add(right.get(j));
				j++;
			}
		}

		while (i < left.size()) {
			result.add(left.get(i));
			i++;
		}

		while (j < right.size()) {
			result.add(right.get(j));
			j++;
		}

		return result;
	}

	/**
	 * Sorterar listan med quick sort
	 * 
	 * @return en ny sorterbar lista med elementen i sorterad ordning
	 */
	@Override
	public SortableList<T> quickSort() {
		ArrayList<T> copy = toArrayList();
		quickSort(copy, 0, copy.size() - 1);
		return toSortableList(copy);
	}

	/**
	 * Sorterar en lista på ett rekursivt sätt med quick sort
	 * 
	 * @param list listan som skall sorteras
	 * @param low lägsta indexet
	 * @param high högsta indexet
	 */
	private void quickSort(ArrayList<T> list, int low, int high) {
		if (low < high) {
			int pivotIndex = partition(list, low, high);

			quickSort(list, low, pivotIndex - 1);
			quickSort(list, pivotIndex + 1, high);
		}
	}

	/**
	 * Delar upp listan runt ett specifikt pivot element
	 * 
	 * @param list listan som skall delas upp
	 * @param low lägsta indexet
	 * @param high högsta indexet
	 * @return pivot elementets nya index
	 */
	private int partition(ArrayList<T> list, int low, int high) {
		T pivot = list.get(high);
		int i = low - 1;

		for (int j = low; j < high; j++) {
			if (list.get(j).compareTo(pivot) <= 0) {
				i++;
				swap(list, i, j);
			}
		}

		swap(list, i + 1, high);
		return i + 1;
	}

	/**
	 * Byter plats på två element i listan
	 * 
	 * @param list listan där det specifika bytet skall ske
	 * @param firstIndex första indexet
	 * @param secondIndex andra indexet
	 */
	private void swap(ArrayList<T> list, int firstIndex, int secondIndex) {
		T temp = list.get(firstIndex);
		list.set(firstIndex, list.get(secondIndex));
		list.set(secondIndex, temp);
	}

	/**
	 * Konverterar den interna lagringen till en ArrayList
	 * 
	 * @return en arraylist med alla element
	 */
	private ArrayList<T> toArrayList() {
		ArrayList<T> list = new ArrayList<>();

		for (T element : storage) {
			list.add(element);
		}

		return list;
	}
	
	/**
	 * Konverterar en ArrayList till en sorterbar lista
	 * 
	 * @param list listan som skall konverteras
	 * @return en ny sorterbar lista
	 */
	private SortableList<T> toSortableList(ArrayList<T> list) {
		SortableLinkedList<T> sortedList = new SortableLinkedList<>();

		for (T element : list) {
			sortedList.add(element);
		}

		return sortedList;
	}
}