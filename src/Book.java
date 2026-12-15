// Task 2
public class Book {
    // Task 2: fields
    String isbn;
    String title;
    String author;
    int year;
    boolean available = true;

    // Task 4: constructors
    Book(String isbn, String title, String author, int year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
    }

    Book(String title, String author, int year) {
        this("N/A", title, author, year);
    }

    Book() {
        this("N/A", "Untitled", "Unknown", 0);
    }

    // Task 2: methods
    void printInfo() {
        System.out.println(title + " by " + author + " (" + year + ")");
    }

    boolean isAvailable() {
        return available;
    }

    void borrow() {
        available = false;
    }

    void returnBook() {
        available = true;
    }
}
