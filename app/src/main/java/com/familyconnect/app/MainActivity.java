
package com.familyconnect.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends Activity {

    private FirebaseAuth auth;
    private EditText emailInput, passwordInput;
    private TextView title, switchText;
    private Button actionButton;
    private boolean isRegister = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        auth = FirebaseAuth.getInstance();
        showScreen();
    }

    private void showScreen() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(35, 35, 35, 35);
        layout.setBackgroundColor(Color.WHITE);

        title = new TextView(this);
        title.setText("Family Connect");
        title.setTextSize(28);
        title.setTextColor(Color.BLUE);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        emailInput = new EditText(this);
        emailInput.setHint("अपना Email लिखें");
        emailInput.setInputType(33);
        layout.addView(emailInput);

        passwordInput = new EditText(this);
        passwordInput.setHint("Password लिखें");
        passwordInput.setInputType(129);
        layout.addView(passwordInput);

        actionButton = new Button(this);
        actionButton.setText("Register करें");
        layout.addView(actionButton);

        switchText = new TextView(this);
        switchText.setText("पहले से अकाउंट है? Login करें");
        switchText.setTextSize(16);
        switchText.setTextColor(Color.BLUE);
        switchText.setGravity(Gravity.CENTER);
        switchText.setPadding(0, 25, 0, 0);
        layout.addView(switchText);

        actionButton.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Email और Password भरें", Toast.LENGTH_SHORT).show();
                return;
            }

            if (password.length() < 6) {
                Toast.makeText(this, "Password कम से कम 6 अक्षर का होना चाहिए", Toast.LENGTH_SHORT).show();
                return;
            }

            if (isRegister) {
                auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(this, "Login सफल हुआ", Toast.LENGTH_LONG).show();
                        } else {
                            Toast.makeText(this, "Login नहीं हुआ: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    });
            } else {
                auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(this, "Registration सफल हुआ", Toast.LENGTH_LONG).show();
                        } else {
                            Toast.makeText(this, "Registration नहीं हुआ: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    });
            }
        });

        switchText.setOnClickListener(v -> {
            isRegister = !isRegister;
            actionButton.setText(isRegister ? "Login करें" : "Register करें");
            switchText.setText(isRegister ?
                "नया अकाउंट बनाना है? Register करें" :
                "पहले से अकाउंट है? Login करें");
        });

        setContentView(layout);
    }
}
