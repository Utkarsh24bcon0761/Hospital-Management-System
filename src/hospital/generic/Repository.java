package hospital.generic;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Generic Repository - demonstrates Generics in Java.
 * Syllabus Topic: Generics (Generic Classes, Generic Methods, Bounded Type Parameters)
 */
public class Repository<T> {
    private List<T> items;
    private String repositoryName;

    public Repository(String repositoryName) {
        this.items = new ArrayList<>();
        this.repositoryName = repositoryName;
    }

    // Generic method to add
    public void add(T item) {
        items.add(item);
    }

    // Generic method to remove
    public boolean remove(T item) {
        return items.remove(item);
    }

    // Get all items
    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    // Get count
    public int count() {
        return items.size();
    }

    // Check if empty
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Clear repository
    public void clear() {
        items.clear();
    }

    // Generic method to find by index
    public Optional<T> get(int index) {
        if (index >= 0 && index < items.size()) {
            return Optional.of(items.get(index));
        }
        return Optional.empty();
    }

    // Static generic utility method - print any list
    public static <E> void printList(List<E> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("  [Empty list]");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + list.get(i));
        }
    }

    // Generic method with bounded type parameter - only for Comparable types
    public static <T extends Comparable<T>> T findMax(List<T> list) {
        if (list == null || list.isEmpty()) return null;
        T max = list.get(0);
        for (T item : list) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }

    public String getRepositoryName() {
        return repositoryName;
    }

    @Override
    public String toString() {
        return "Repository[" + repositoryName + "] - " + items.size() + " items";
    }
}
