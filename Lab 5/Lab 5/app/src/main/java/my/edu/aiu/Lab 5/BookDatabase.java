package my.edu.aiu.shelved;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class BookDatabase extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "MyBook.db";
    public static final int DATABASE_VERSION = 1;

    // Define table and column names as constants
    public static final String TABLE_BOOKS = "books";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_PRICE = "price";
    public static final String COLUMN_IS_EBOOK = "isEBook";
    public static final String COLUMN_BOUGHT_DATE = "boughtDate";

    // SQL statement to create the table
    private static final String SQL_CREATE_TABLE =
            "CREATE TABLE " + TABLE_BOOKS + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                    COLUMN_TITLE + " TEXT NOT NULL," +
                    COLUMN_PRICE + " REAL NOT NULL," +
                    COLUMN_IS_EBOOK + " INTEGER NOT NULL," + // 1 for true, 0 for false
                    COLUMN_BOUGHT_DATE + " TEXT NOT NULL)";

    public BookDatabase(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // A simple upgrade policy: drop the old table and create a new one
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKS);
        onCreate(db);
    }

    /**
     * Adds a new book to the database.
     * @param book The book object to add.
     */
    public void addBook(Book book) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_TITLE, book.getTitle());
        cv.put(COLUMN_PRICE, book.getPrice());
        cv.put(COLUMN_IS_EBOOK, book.isEBook() ? 1 : 0);
        cv.put(COLUMN_BOUGHT_DATE, book.getBoughtDate());
        db.insert(TABLE_BOOKS, null, cv);
        db.close();
    }

    /**
     * Retrieves all books from the database.
     * @return A list of all Book objects.
     */
    public List<Book> getAllBooks() {
        List<Book> bookList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOKS;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRICE));
                boolean isEBook = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_EBOOK)) == 1;
                String boughtDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOUGHT_DATE));
                // Use the constructor that includes the ID
                Book book = new Book(id, title, price, isEBook, boughtDate);
                bookList.add(book);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return bookList;
    }

    /**
     * Retrieves a single book from the database by its ID.
     * @param id The ID of the book to retrieve.
     * @return The Book object if found, otherwise null.
     */
    public Book getBook(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Book book = null;

        // Define the query to get a specific book
        Cursor cursor = db.query(TABLE_BOOKS,
                new String[]{COLUMN_ID, COLUMN_TITLE, COLUMN_PRICE, COLUMN_IS_EBOOK, COLUMN_BOUGHT_DATE},
                COLUMN_ID + "=?", // The WHERE clause
                new String[]{String.valueOf(id)}, // The value for the WHERE clause
                null, null, null, null);

        // If a result is found, create the book object
        if (cursor != null && cursor.moveToFirst()) {
            String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
            double price = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRICE));
            boolean isEBook = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_EBOOK)) == 1;
            String boughtDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOUGHT_DATE));

            // Create the book object using the data from the database
            book = new Book(id, title, price, isEBook, boughtDate);
            cursor.close();
        }

        db.close();
        return book;
    }

    /**
     * Deletes a book from the database by its ID.
     * @param bookId The ID of the book to delete.
     */
    public void deleteBook(int bookId) {
        SQLiteDatabase db = this.getWritableDatabase();
        // Delete the row where the ID matches
        db.delete(TABLE_BOOKS, COLUMN_ID + " = ?", new String[]{String.valueOf(bookId)});
        db.close();
    }

    /**
     * Updates an existing book in the database.
     * @param book The book object with updated information.
     * @return The number of rows affected.
     */
    public int updateBook(Book book) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_TITLE, book.getTitle());
        cv.put(COLUMN_PRICE, book.getPrice());
        cv.put(COLUMN_IS_EBOOK, book.isEBook() ? 1 : 0);
        cv.put(COLUMN_BOUGHT_DATE, book.getBoughtDate());

        // Update the row where the ID matches
        int rowsAffected = db.update(TABLE_BOOKS, cv, COLUMN_ID + " = ?", new String[]{String.valueOf(book.getId())});
        db.close();
        return rowsAffected;
    }
}
