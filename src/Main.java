//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main { // Changed void main() to public static void main(String[] args) for standard Java entry point
    public static void main(String[] args) {
        System.out.println("ArrayList Example");

        // Create a new library
        Library myLibrary = new Library();

        // Create some books
        /*
        Book book1 = new Book("The Lord of the Rings", "J.R.R. Tolkien", 1954);
        Book book2 = new Book("Pride and Prejudice", "Jane Austen", 1813);
        Book book3 = new Book("1984", "George Orwell", 1949);
        Book book4 = new Book("To Kill a Mockingbird", "Harper Lee", 1960);
        */
        // Add books to the library

        // List all books in the library
        myLibrary.listAllBooks();

        // Check availability


        // Remove a book

        // Try to remove a book that's not there

        // List all books again to see the change

        // Mark a book as unavailable and check again

    }
}
