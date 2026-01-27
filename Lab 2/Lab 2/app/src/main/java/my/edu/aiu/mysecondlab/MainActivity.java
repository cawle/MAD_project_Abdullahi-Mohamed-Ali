package my.edu.aiu.mysecondlab;

import android.content.Intent;import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1. Declare the UI elements from your layout
    private EditText editTextUsername;
    private EditText editTextPassword;
    private Button buttonLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This links the Java file to your XML layout file
        setContentView(R.layout.activity_main);

        // 2. Initialize the UI elements by finding them using their ID from the XML
        editTextUsername = findViewById(R.id.username); // Your username field
        editTextPassword = findViewById(R.id.pass);     // Your password field
        buttonLogin = findViewById(R.id.button_login);  // Your login button

        // 3. Set a listener to handle the click event on the login button
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // When the button is clicked, call the handleLogin method
                handleLogin();
            }
        });
    }

    /**
     * This method is called when the login button is clicked.
     * It validates the user's credentials against predefined values.
     */
    private void handleLogin() {
        // 4. Get the text that the user entered and remove whitespace
        String username = editTextUsername.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        // 5. Check if either field is empty and show a warning
        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter both username and password", Toast.LENGTH_SHORT).show();
            return; // Stop the method if validation fails
        }

        // --- SIMULATED DATABASE AUTHENTICATION ---
        // 6. Check if the credentials match your specified values.
        if (username.equals("cawle") && password.equals("12345678")) {
            // Credentials are correct
            Toast.makeText(this, "Login Successful!", Toast.LENGTH_LONG).show();

            // After successful login, you would typically navigate to a new screen.
            // For example, to open a "DashboardActivity":
            // Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
            // startActivity(intent);
            // finish(); // This closes the login activity

        } else {
            // Credentials are incorrect
            Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
        }
    }
}
