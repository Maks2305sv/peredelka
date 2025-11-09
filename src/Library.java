import java.util.Arrays;
import java.util.Scanner;

public class Library {
    private Rack[] rack;

    public Library(Rack[] rack) {
        this.rack = rack;
    }

    Scanner sc = new Scanner(System.in);

    public int racksCount() {
        return rack.length;
    }

    public Rack getRack(int index) {
        if (index < 0 || index >= rack.length) return null;
        else return rack[index];
    }

    public int totalBooksInLibrary() {
        int resault = 0;
        for (Rack raks : rack) {
            resault += raks.totalBooksInRack();
        }
        return resault;
    }

    public Book findByTitle(String title) {
        Book resault = null;
        for (int i = 0; i < rack.length; i++) {
            for (int j = 0; j < rack[i].totalShelfInThisRack(); j++) {
                for (int f = 0; f < rack[i].getShelf(j).totalBooksInShelf(); f++) {
                    if (rack[i].getShelf(j).get(f).getTitle().equals(title)) {
                        resault = rack[i].getShelf(j).get(f);
                    }
                }
            }
        }
        return resault;
    }

    public Book findByTitle(int index) {
        Book resault = null;
        for (int i = 0; i < rack.length; i++) {
            for (int j = 0; j < rack[i].totalShelfInThisRack(); j++) {
                for (int f = 0; f < rack[i].getShelf(j).totalBooksInShelf(); f++) {
                    if (f == index) {
                        resault = rack[i].getShelf(j).get(f);
                    }
                }
            }
        }
        if (resault == null) {
            System.err.println("error index");
            return findByTitle(sc.nextInt());
        } else return resault;
    }

    @Override
    public String toString() {
        return "Library{" +
                "rack=" + Arrays.toString(rack) +
                '}';
    }
}

