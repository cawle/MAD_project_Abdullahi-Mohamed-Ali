package my.edu.aiu.shelved;

// No need for java.time.LocalDate if we are storing the date as a String
// to match the database and UI.

public class Book {
    private int id;
    private String title;
    private double price;
    private boolean isEBook;
    private String boughtDate; // CHANGED: This now matches the database and MainActivity

    /**
     * Main constructor used throughout the app.
     * Initializes a Book with all its details.
     */
    public Book(String title, double price, boolean isEBook, String boughtDate) {
        // We don't set the ID here because the database will autoincrement it.
        this.title = title;
        this.price = price;
        this.isEBook = isEBook;
        this.boughtDate = boughtDate;
    }

    /**
     * Optional: A constructor to create a book object when retrieving it from the database,
     * including its ID.
     */
    public Book(int id, String title, double price, boolean isEBook, String boughtDate) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.isEBook = isEBook;
        this.boughtDate = boughtDate;
    }


    // --- Getters ---
    public int getId() { return id; }
    public String getTitle() { return title; }
    public double getPrice() { return price; }
    public boolean isEBook() { return isEBook; }
    public String getBoughtDate() { return boughtDate; } // CHANGED: Getter for boughtDate


    // --- Setters ---
    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setPrice(double price) { this.price = price; }
    public void setEBook(boolean isEBook) { this.isEBook = isEBook; }
    public void setBoughtDate(String boughtDate) { this.boughtDate = boughtDate; } // CHANGED: Setter for boughtDate

    /**
     * Returns a string representation of the book, useful for debugging.
     */
    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", price=" + price +
                ", isEBook=" + isEBook +
                ", boughtDate='" + boughtDate + '\'' +
                '}';
    }
}
