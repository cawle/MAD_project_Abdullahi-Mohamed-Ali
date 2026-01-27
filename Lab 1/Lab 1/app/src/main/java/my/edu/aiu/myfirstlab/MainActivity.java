package my.edu.aiu.myfirstlab;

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

public class MainActivity extends AppCompatActivity {

    private Button btnSubmit;
    private TextView labelWelcome;
    private EditText editNameBox;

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

        // Match XML IDs
        labelWelcome = findViewById(R.id.labelWelcome);
        btnSubmit   = findViewById(R.id.btnSubmit);
        editNameBox = findViewById(R.id.editNameBox);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Update text on screen
                labelWelcome.setText("Albukhary International University");

                // Show Toast
                String name = editNameBox.getText().toString().trim();
                Toast.makeText(MainActivity.this, "Welcome " + name, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
