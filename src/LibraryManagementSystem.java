import java.util.ArrayList;
import java.util.Scanner;

class Book {
    public String title;
    public String author;
    public boolean isAvailable;

    public void setTitle(String title) {
        this.title = title;
    }
    public String getTitle() {
        return title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    Book() {}

    Book(String title, String author, boolean isAvailable) {
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
    }

    @Override
    public String toString() {
        return "Book{" +
                "author='" + author + '\'' +
                ", title='" + title + '\'' +
                ", isAvailable=" + isAvailable +
                '}';
    }
}

class Library {
    public ArrayList<Book> books = new ArrayList<>();

    public void addBook(String title, String author) {
        books.add(new Book(title, author, true));
        System.out.println("Book has been added successfully...");
    }

    public void displayBook() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library...");
        } else {
            System.out.println("Available books in the library: ");
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    public void borrowBook(String title) {
        for(Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (book.isAvailable) {
                    book.isAvailable = false;
                    System.out.println("You have successfully borrowed...");
                } else {
                    System.out.println("Sorry, the book is currently borrowed...");
                }
                return;
            }
        }
        System.out.println("Book was not found in the library...");
    }

    public void returnBook(String title) {
        for(Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (!book.isAvailable) {
                    book.isAvailable = true;
                    System.out.println("You have successfully returned...");
                } else {
                    System.out.println("This book was not borrowed...");
                }
                return;
            }
        }
        System.out.println("Book was not found in the library...");
    }
}
public class LibraryManagementSystem {
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        Library library = new Library();
        boolean exit = false;
        while (!exit) {
            System.out.println("\n====Library Management System====");
            System.out.println("1. Add a new book ");
            System.out.println("2. Display all books ");
            System.out.println("3. Borrow a book ");
            System.out.println("4. Return a book ");
            System.out.println("5. Exit ");
            System.out.println("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addBookToLibrary(library);
                    break;
                case 2:
                    library.displayBook();
                    break;
                case 3:
                    borrowBookFromLibrary(library);
                    break;
                case 4:
                    returnBookToLibrary(library);
                    break;
                case 5:
                    exit = true;
                    System.out.println("Exiting the library management system...BYE");
                    break;
                default:
                    System.out.println("Please select a valid menu option.");
            }
        }

    }

    private static void addBookToLibrary(Library library) {
        System.out.println("Enter the title of the book: ");
        String title = scanner.nextLine();
        System.out.println("Enter the author of the book: ");
        String author = scanner.nextLine();
        library.addBook(title, author);
    }

    private static void borrowBookFromLibrary(Library library) {
        System.out.println("Enter the title of the book to borrow: ");
        String title = scanner.nextLine();
        library.borrowBook(title);
    }

    private static void returnBookToLibrary(Library library) {
        System.out.println("Enter the title of the book to return: ");
        String title = scanner.nextLine();
        library.returnBook(title);
    }


}
