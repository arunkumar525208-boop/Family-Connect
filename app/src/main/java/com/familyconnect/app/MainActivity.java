
package com.familyconnect.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Button;
import android.text.InputType;
import android.view.View;

import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends Activity {

    private FirebaseAuth auth;
    private EditText emailInput, passwordInput;
    private TextView message;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        auth = FirebaseAuth.getInstance();

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("Family Connect");
        title.setTextSize(28);
        title.setTextColor(Color.BLUE);
        title.setGravity(Gravity.CENTER);

        emailInput = new EditText(this);
        emailInput.setHint("Email");
        emailInput.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);

        passwordInput = new EditText(this);
        passwordInput.setHint("Password");
        passwordInput.setInputType(
            InputType.TYPE_CLASS_TEXT |
            InputType.TYPE_TEXT_VARIATION_PASSWORD
        );

        Button registerButton = new Button(this);
        registerButton.setText("Register");

        Button loginButton = new Button(this);
        loginButton.setText("Login");

        Button logoutButton = new Button(this);
        logoutButton.setText("Logout");

        message = new TextView(this);
        message.setTextSize(16);
        message.setTextColor(Color.BLACK);
        message.setGravity(Gravity.CENTER);

        layout.addView(title);
        layout.addView(emailInput);
        layout.addView(passwordInput);
        layout.addView(registerButton);
        layout.addView(loginButton);
        layout.addView(logoutButton);
        layout.addView(message);

        setContentView(layout);

        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailInput.getText().toString().trim();
                String password = passwordInput.getText().toString();

                if (email.isEmpty() || password.length() < 6) {
                    message.setText("Enter email and password (minimum 6 characters).");
                    return;
                }

                auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            message.setText("Registration successful!");
                        } else {
                            message.setText("Error: " +
                                task.getException().getMessage());
                        }
                    });
            }
        });

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailInput.getText().toString().trim();
                String password = passwordInput.getText().toString();

                auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            message.setText("Login successful!");
                        } else {
                            message.setText("Login failed: " +
                                task.getException().getMessage());
                        }
                    });
            }
        });

        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                auth.signOut();
                message.setText("Logged out successfully.");
            }
        });
    }
}
