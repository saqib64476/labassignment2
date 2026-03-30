public class AudioBook extends EBook {
    protected String narrator;
    protected int duration;

    public AudioBook(String title, String author, String fileFormat, double fileSize, String narrator, int duration) {
        super(title, author, fileFormat, fileSize); // Sends info up to EBook
        this.narrator = narrator;
        this.duration = duration;
    }

    @Override
    public void display() {
        super.display(); // Runs EBook's display (which runs Book's display!)
        System.out.println("Narrated by: " + narrator + " | Length: " + duration + " mins");
    }

    @Override
    public String toString() {
        return "AudioBook: " + title;
    }
}