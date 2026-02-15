import java.util.ArrayList;

public class LibraryUtility {

    public static int countTotalBooks(ArrayList<LibraryBook> books) {
        return books.size();
    }

    public static void displaySystemMessage() {
        System.out.println("Welcome to the Library Management System");
    }

    public static void main(String[] args) {

        displaySystemMessage();

        LibraryBook book1 = new LibraryBook(
                "Java Programming",
                101,
                "James Gosling"
        );

        LibraryBook book2 = new LibraryBook(
                "Data Structures",
                102,
                "Mark Allen Weiss",
                "DSA concepts explained"
        );

        ReferenceBook refBook = new ReferenceBook(
                "Encyclopedia",
                201,
                "Britannica"
        );

        book1.issueBook("Sanjivini");
        book1.issueBook("Sanjivini", 10);
        book1.returnBook();

        refBook.issueBook("Sanjivini");

        book1.displayBookDetails();
        System.out.println();
        refBook.displayBookDetails();

        ArrayList<LibraryBook> books = new ArrayList<>();
        books.add(book1);
        books.add(book2);
        books.add(refBook);

        System.out.println("\nTotal books in system: " + countTotalBooks(books));
    }
}
