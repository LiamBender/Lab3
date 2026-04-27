package aod.lab3;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * 
 * En sorterbar länkad lista
 *
 * @author Liam Bendiksen
 * @version 2026-04-27
 */

public class SortableLinkedList<T extends Comparable<? super T>> implements SortableList<T> {

	private List<T> storage;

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

	@Override
	public SortableList<T> mergeSort() {
		ArrayList<T> copy = toArrayList();
		copy = mergeSort(copy);
		return toSortableList(copy);
	}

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

	@Override
	public SortableList<T> quickSort() {
		ArrayList<T> copy = toArrayList();
		quickSort(copy, 0, copy.size() - 1);
		return toSortableList(copy);
	}

	private void quickSort(ArrayList<T> list, int low, int high) {
		if (low < high) {
			int pivotIndex = partition(list, low, high);

			quickSort(list, low, pivotIndex - 1);
			quickSort(list, pivotIndex + 1, high);
		}
	}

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

	private void swap(ArrayList<T> list, int firstIndex, int secondIndex) {
		T temp = list.get(firstIndex);
		list.set(firstIndex, list.get(secondIndex));
		list.set(secondIndex, temp);
	}

	private ArrayList<T> toArrayList() {
		ArrayList<T> list = new ArrayList<>();

		for (T element : storage) {
			list.add(element);
		}

		return list;
	}

	private SortableList<T> toSortableList(ArrayList<T> list) {
		SortableLinkedList<T> sortedList = new SortableLinkedList<>();

		for (T element : list) {
			sortedList.add(element);
		}

		return sortedList;
	}
}