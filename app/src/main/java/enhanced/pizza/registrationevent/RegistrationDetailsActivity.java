package enhanced.pizza.registrationevent;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegistrationDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_registration_details);
        TextView detailsNameText = findViewById(R.id.detailsNameText);
        TextView detailsEmailText = findViewById(R.id.detailsEmailText);
        String name = getIntent().getStringExtra(MainActivity.EXTRA_NAME);
        String email = getIntent().getStringExtra(MainActivity.EXTRA_EMAIL);
        if (name == null) {
            name = "Name not provided";
        }
        if (email == null) {
            email = "Email not provided";
        }
        detailsNameText.setText("Registered: " + name);
        detailsEmailText.setText(email);
        });
    }
}