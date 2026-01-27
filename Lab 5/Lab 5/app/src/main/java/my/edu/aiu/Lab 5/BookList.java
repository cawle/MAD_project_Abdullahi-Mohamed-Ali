package my.edu.aiu.shelved;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class BookList extends AppCompatActivity {

    private ListView bookListView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_book_list);

        // Initialize the ListView from the layout
        bookListView = findViewById(R.id.listBooks);

        // Load the saved books and display them
        loadAndDisplayBooks();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void loadAndDisplayBooks() {
        // 1. Get SharedPreferences and retrieve the JSON string
        SharedPreferences sp = getSharedPreferences("ShelvedPrefs", MODE_PRIVATE);
        String booksJson = sp.getString("books_json", "[]");

        // 2. Create a list to hold the book titles for the adapter
        ArrayList<String> bookTitles = new ArrayList<>();

        try {
            // 3. Parse the JSON array
            JSONArray jsonArray = new JSONArray(booksJson);

            // 4. Loop through the array and extract each book's title
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject bookObject = jsonArray.getJSONObject(i);
                String title = bookObject.getString("title");
                bookTitles.add(title);
            }

        } catch (JSONException e) {
            // If there's an error parsing, show a toast message
            Toast.makeText(this, "Error loading books.", Toast.LENGTH_SHORT).show();
        }

        // 5. Create an ArrayAdapter to display the book titles
        //    android.R.layout.simple_list_item_1 is a built-in Android layout for a single line of text
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                bookTitles
        );

        // 6. Set the adapter on the ListView to display the data
        bookListView.setAdapter(adapter);

        // Optional: Show a message if the list is empty
        if (bookTitles.isEmpty()) {
            Toast.makeText(this, "No books saved yet.", Toast.LENGTH_SHORT).show();
        }
    }
}
