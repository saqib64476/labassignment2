public class EBook extends Book {
    protected String fileFormat;
    protected double fileSize;

    public EBook(String title, String author, String fileFormat, double fileSize) {
        super(title, author); // This sends title/author up to the Book class
        this.fileFormat = fileFormat;
        this.fileSize = fileSize;
    }

    @Override
    public void display() {
        super.display(); // This runs the Book's display first
        System.out.println("Format: " + fileFormat + " | Size: " + fileSize + "MB");
    }

    @Override
    public String toString() {
        return "EBook: " + title;
    }
}