import java.util.Arrays;

public class Rack {
    private Shelf[] shelves;

    public Rack(Shelf[] shelves) {
        this.shelves = shelves;
    }

    public Shelf getShelf(int index) {
        if (index < 0 || index >= shelves.length) return null;
        else return shelves[index];
    }

    public int totalBooksInRack() {
        int totalBooks = 0;
        for (Shelf shelf : shelves) {
            totalBooks += shelf.totalBooksInShelf();
        }
        return totalBooks;
    }

    public int totalShelfInThisRack() {
        return shelves.length;
    }

    public int findFirstByTitle(String title) {
        for (Shelf shelf : shelves) {
            for (int i = 0; i < shelf.totalBooksInShelf(); i++) {
                if (shelf.get(i).getTitle().equals(title)) return i;
            }
        }
        return -1;
    }

    @Override
    public String toString() {
        return "Rack{" +
                "shelves=" + Arrays.toString(shelves) +
                '}';
    }
}

