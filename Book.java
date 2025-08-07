import java.util.ArrayList;
import java.util.List;

class Book {
    String title;
    String author;
    String description;

    // Constructor
    Book(String title, String author, String description) {
        this.title = title;
        this.author = author;
        this.description = description;
    }

    // Method to display book details
    void display() {
        System.out.println("📘 Title      : " + title);
        System.out.println("✍️  Author     : " + author);
        System.out.println("📝 Description: " + description);
        System.out.println("--------------------------------------");
    }
}

public class BookList {

    public static void main(String[] args) {
        // Create a list to store books
        List<Book> books = new ArrayList<>();

        // Add books
        books.add(new Book("The Alchemist", "Paulo Coelho", 
            "A young shepherd follows his dream to find treasure and discovers his personal legend."));
        books.add(new Book("1984", "George Orwell", 
            "A chilling novel about government surveillance and totalitarianism."));
        books.add(new Book("Wings of Fire", "Dr. A.P.J. Abdul Kalam", 
            "The inspiring autobiography of India's missile man and former President."));
        books.add(new Book("Atomic Habits", "James Clear", 
            "A practical guide to building good habits and breaking bad ones."));

        // Display all books
        System.out.println("========= MY BOOK LIST =========\n");
        for (Book book : books) {
            book.display();
        }
    }
}
