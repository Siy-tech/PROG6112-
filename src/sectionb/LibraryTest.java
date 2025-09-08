package sectionb;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {

    @Test
    public void testAddBook() {
        Library library = new Library(2);
        assertTrue(library.addBook("Java Basics", "James Gosling"));
        assertTrue(library.addBook("Effective Java", "Joshua Bloch"));
        assertFalse(library.addBook("Too Many Books", "Unknown"));
    }

    @Test
    public void testBorrowBook() {
        Library library = new Library(1);
        library.addBook("Java Basics", "James Gosling");
        assertTrue(library.borrowBook("Java Basics"));
        assertFalse(library.borrowBook("Java Basics"));
    }

    @Test
    public void testReturnBook() {
        Library library = new Library(1);
        library.addBook("Java Basics", "James Gosling");
        library.borrowBook("Java Basics");
        assertTrue(library.returnBook("Java Basics"));
        assertFalse(library.returnBook("Unknown"));
    }

    @Test
    public void testPrintReport() {
        Library library = new Library(1);
        library.addBook("Java Basics", "James Gosling");
        String report = library.printReport();
        assertTrue(report.contains("Java Basics"));
        assertTrue(report.contains("Available: true"));
    }
}
