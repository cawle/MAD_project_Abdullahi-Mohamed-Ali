package my.edu.aiu.shelved;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText editTitle, editPrice;
    private TextView textBoughtDate, textBookTypeRegular, textBookTypeEBook;

    private String selectedType = "Regular"; // Default to "Regular"

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        editTitle = findViewById(R.id.editTitle);
        editPrice = findViewById(R.id.editPrice);
        textBookTypeRegular = findViewById(R.id.textBookTypeRegular);
        textBookTypeEBook = findViewById(R.id.textBookTypeEBook);
        Button buttonBoughtDate = findViewById(R.id.buttonBoughtDate);
        textBoughtDate = findViewById(R.id.textBoughtDate);
        Button buttonAdd = findViewById(R.id.buttonAdd);
        Button buttonBookList = findViewById(R.id.buttonBookList);

        // Set click listeners
        buttonBoughtDate.setOnClickListener(this);
        buttonAdd.setOnClickListener(this);
        buttonBookList.setOnClickListener(this);
        textBookTypeRegular.setOnClickListener(this);
        textBookTypeEBook.setOnClickListener(this);

        // Set initial state
        selectType(selectedType);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.buttonBoughtDate) {
            showDatePicker();
        } else if (id == R.id.textBookTypeRegular) {
            selectType("Regular");
        } else if (id == R.id.textBookTypeEBook) {
            selectType("EBook");
        } else if (id == R.id.buttonAdd) {
            saveBook();
        } else if (id == R.id.buttonBookList) {
            Intent intent = new Intent(MainActivity.this, BookList.class);
            startActivity(intent);
        }
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(
                MainActivity.this,
                (view, year, month, dayOfMonth) -> textBoughtDate.setText(year + "-" + (month + 1) + "-" + dayOfMonth),
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        ).show();
    }

    private void selectType(String type) {
        selectedType = type;
        if ("Regular".equals(type)) {
            textBookTypeRegular.setBackgroundColor(0xFFB3E5FC); // light blue
            textBookTypeEBook.setBackgroundColor(0xFFEEEEEE);   // grey
        } else {
            textBookTypeEBook.setBackgroundColor(0xFFB3E5FC);
            textBookTypeRegular.setBackgroundColor(0xFFEEEEEE);
        }
    }

    private void saveBook() {
        // --- Get user input and validate ---
        String title = editTitle.getText().toString().trim();
        String priceStr = editPrice.getText().toString().trim();
        String boughtDate = textBoughtDate.getText().toString().trim();

        if (title.isEmpty()) {
            editTitle.setError("Title is required");
            editTitle.requestFocus();
            return;
        }

        if (priceStr.isEmpty()) {
            editPrice.setError("Price is required");
            editPrice.requestFocus();
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            editPrice.setError("Invalid price");
            editPrice.requestFocus();
            return;
        }

        if (price < 0) {
            editPrice.setError("Price must be positive");
            editPrice.requestFocus();
            return;
        }

        if (boughtDate.isEmpty() || boughtDate.equals("YYYY-MM-DD")) {
            Toast.makeText(this, "Please select a bought date", Toast.LENGTH_SHORT).show();
            return;
        }

        // --- Create Book object ---
        boolean isEBook = "EBook".equals(selectedType);
        Book newBook = new Book(title, price, isEBook, boughtDate);

        // --- 1. Save to SQLite Database ---
        try {
            BookDatabase dbHelper = new BookDatabase(this);
            dbHelper.addBook(newBook);
        } catch (Exception e) {
            Toast.makeText(this, "Database save failed ❌", Toast.LENGTH_SHORT).show();
            e.printStackTrace(); // For debugging
            return; // Stop if database save fails
        }

        // --- 2. Save to SharedPreferences (for future Firebase sync) ---
        SharedPreferences sp = getSharedPreferences("ShelvedPrefs", MODE_PRIVATE);
        String existingJson = sp.getString("books_json", "[]");

        try {
            JSONArray jsonArray = new JSONArray(existingJson);
            JSONObject bookJson = new JSONObject();
            bookJson.put("title", newBook.getTitle());
            bookJson.put("price", newBook.getPrice());
            bookJson.put("type", selectedType); // "Regular" or "EBook"
            bookJson.put("boughtDate", newBook.getBoughtDate());
            jsonArray.put(bookJson);
            sp.edit().putString("books_json", jsonArray.toString()).apply();
        } catch (JSONException e) {
            Toast.makeText(this, "SharedPreferences save failed ❌", Toast.LENGTH_SHORT).show();
            e.printStackTrace(); // For debugging
            return;
        }

        // --- If both saves are successful ---
        Toast.makeText(this, "Book saved successfully ✅", Toast.LENGTH_SHORT).show();

        // Clear the form for the next entry
        editTitle.setText("");
        editPrice.setText("");
        textBoughtDate.setText("YYYY-MM-DD");
        selectType("Regular");
        editTitle.requestFocus();
    }
}
