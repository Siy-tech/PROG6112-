package sectionb;

public class Library {
    private Book[] books;
    private int count;

    public Library(int size) {
        books = new Book[size];
        count = 0;
    }

    //method to add the books
    public boolean addBook(String title, String author) {
        if (count < books.length) {
            books[count] = new Book(title, author);
            count++;
            return true;
        }
        return false;
    }

    public boolean borrowBook(String title) {
        for (Book b : books) {
            if (b != null && b.getTitle().equalsIgnoreCase(title)) {
                if (b.isAvailable()) {
                    b.setAvailable(false);
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public boolean returnBook(String title) {
        for (Book b : books) {
            if (b != null && b.getTitle().equalsIgnoreCase(title)) {
                b.setAvailable(true);
                return true;
            }
        }
        return false;
    }

    //method to print library report
    public String printReport() {
        StringBuilder sb = new StringBuilder("\n **************** Library Report **************\n");

        int number = 1;
        for (Book b : books) {
            if (b != null) {
                sb.append(number).append(".")
                        .append(b.getTitle())
                        .append(" by ").append(b.getAuthor())
                        .append(" | Available: ").append(b.isAvailable())
                        .append("\n");
                number++;
            }
        }
        return sb.toString();
    }
}
