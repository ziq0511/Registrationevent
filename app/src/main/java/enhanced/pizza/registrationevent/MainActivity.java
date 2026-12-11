package enhanced.pizza.registrationevent;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "com.example.campusevents.EXTRA_NAME";
    public static final String EXTRA_EMAIL = "com.example.campusevents.EXTRA_EMAIL";

    private boolean isLinear = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showLinearLayout();

        registerButton.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            if (name.isEmpty()) {
                statusText.setText("Enter your full name first.");
                return;
            }
            if (email.isEmpty()) {
                statusText.setText("Enter your student email first.");
                return;
            }
            Intent intent = new Intent(MainActivity.this,
                    RegistrationDetailsActivity.class);
            intent.putExtra(EXTRA_NAME, name);
            intent.putExtra(EXTRA_EMAIL, email);
            startActivity(intent);
        });
    }

    private void showLinearLayout() {
        setContentView(R.layout.activity_main);
        isLinear = true;
        setupViews();
    }

    private void showRelativeLayout() {
        setContentView(R.layout.activity_main_relative);
        isLinear = false;
        setupViews();
    }

    private void setupViews() {
        EditText etEmail = findViewById(R.id.etEmail);
        TextView tvStatus = findViewById(R.id.tvStatus);
        Button btnRegister = findViewById(R.id.btnRegister);
        Button btnSwitch = findViewById(R.id.btnSwitch);

        btnRegister.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();

            if (email.isEmpty()) {
                tvStatus.setText("Enter your student email first.");
            } else {
                tvStatus.setText("Registered: " + email);
            }
        });

        btnSwitch.setOnClickListener(v -> {
            if (isLinear) {
                showRelativeLayout();
            } else {
                showLinearLayout();
            }
        });
    }
}