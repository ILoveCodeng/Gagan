class Book {
    int bookId;
    String title;
    String author;
    double price;
    static int totalBooks = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    void display() {
        System.out.println("Book ID: " + bookId + ", Title: " + title
                + ", Author: " + author + ", Price: $" + price);
    }

    Book search(int id) {
        return bookId == id ? this : null;
    }

    Book search(String bookTitle) {
        return title.equalsIgnoreCase(bookTitle) ? this : null;
    }

    Book costlierBook(Book other) {
        return price >= other.price ? this : other;
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Book book1 = new Book(101, "The Hobbit", "J.R.R. Tolkien", 15.99);
        Book book2 = new Book(102, "Dune", "Frank Herbert", 19.50);
        Book book3 = new Book(103, "Matilda", "Roald Dahl", 12.75);

        book1.display();
        book2.display();
        book3.display();

        System.out.println("\nSearch by ID:");
        Book found = book2.search(102);
        if (found != null) found.display();
        else System.out.println("Book not found.");

        System.out.println("\nSearch by title:");
        found = book2.search("Dune");
        if (found != null) found.display();
        else System.out.println("Book not found.");

        System.out.println("\nCostlier book:");
        book1.costlierBook(book2).display();

        System.out.println("\nTotal books created: " + Book.totalBooks);
    }
}
