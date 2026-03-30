public class Book {
    protected String title; // "protected" lets children see it
    protected String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void open() { System.out.println(title + " is now open."); }
    public void close() { System.out.println(title + " is now closed."); }

    public void display() {
        System.out.println("Book: " + title + " by " + author);
    }

    public String toString() {
        return "Book: " + title;
    }
}