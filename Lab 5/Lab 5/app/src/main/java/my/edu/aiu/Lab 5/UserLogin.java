package my.edu.aiu.shelved;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UserLogin extends AppCompatActivity implements View.OnClickListener {

    private EditText editUsername;
    private EditText editTextPassword;
    private Button btnLogin;
    private Button btnClear;

    private static final String SAMPLE_LOGIN = "admin@aiu.edu.my";
    private static final String SAMPLE_PASSWORD = "admin1234";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editUsername = findViewById(R.id.editUsername);
        editTextPassword = findViewById(R.id.editTextTextPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnClear = findViewById(R.id.btnClear);

        btnLogin.setOnClickListener(this);
        btnClear.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btnLogin) {
            String username = editUsername.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();

            // Optional: validate email format for AIU domain
            if (!isValidEmail(username)) {
                Toast.makeText(this, "Invalid AIU email (must end with @aiu.edu.my)", Toast.LENGTH_SHORT).show();
                return;
            }

            if (username.equals(SAMPLE_LOGIN) && password.equals(SAMPLE_PASSWORD)) {
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(UserLogin.this, MainActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Login Failed", Toast.LENGTH_SHORT).show();
            }

        } else if (id == R.id.btnClear) {
            editUsername.setText("");
            editTextPassword.setText("");
            editUsername.requestFocus();
        }
    }

    // Email checking validation using expression
    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@aiu\\.edu\\.my$";
        return email != null && email.matches(emailRegex);
    }
}
