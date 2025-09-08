package sectionb;

public class Book extends Item {
    private String author;


    public Book(String title, String author) {
        super(title);
        this.author = author;
    }

    //getter
    public String getAuthor() {
        return author;
    }
}
