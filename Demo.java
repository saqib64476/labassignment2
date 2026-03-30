public class Demo {
    public static void main(String[] args) {
        // Create one of each
        Book b = new Book("Basic Java", "John Smith");
        EBook e = new EBook("Digital Secrets", "Jane Doe", "PDF", 10.5);
        AudioBook a = new AudioBook("The Story", "Bob Ross", "MP3", 200, "Himself", 60);

        // Call the methods for each to show they work
        System.out.println("--- Testing AudioBook ---");
        a.open();
        a.display();
        System.out.println(a.toString());
        a.close();
    }
}