import java.util.Arrays;

public class Shelf {
    private Book[] books;


    public Shelf(Book[] books) {
        this.books = books;
    }

    public int indexOfByTitle(String title) {
        int numberItteration = -1;
        int resault = -1;
        for (Book book : books) {
            numberItteration++;
            if (title.equals(book.getTitle())) {
                resault = numberItteration;
                break;
            }
        }
        return resault;
    }

    public Book get(int index) {
        if (index < 0 || index >= books.length) return null;
        else return books[index];
    }

    public int totalBooksInShelf() {
        return books.length;
    }

    @Override
    public String toString() {
        return "Shelf{" +
                "books=" + Arrays.toString(books) +
                '}';
    }
}