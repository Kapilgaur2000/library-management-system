public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Add books
        library.addBook(new Book("Atomic Habits", "James Clear"));
        library.addBook(new Book("The Alchemist", "Paulo Coelho"));
        library.addBook(new Book("Clean Code", "Robert C. Martin"));

        // Register users
        library.registerUser(new User("Kapil", 101));
        library.registerUser(new User("Sneha", 102));

        // Display current state
        library.displayBooks();
        library.displayUsers();

        // Issue and return operations
        library.issueBook("Atomic Habits", 101);
        library.issueBook("Atomic Habits", 102); 
        library.returnBook("Atomic Habits");
        library.issueBook("Atomic Habits", 102); 

        // Final state
        library.displayBooks();
    }
}
