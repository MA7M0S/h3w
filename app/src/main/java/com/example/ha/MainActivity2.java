package com.example.ha;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    EditText us, pas;
    Button b1,b3;

    SharedPreferences sharedPrefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        us = findViewById(R.id.us);
        pas = findViewById(R.id.pas);
        b1 = findViewById(R.id.log);
        b3 = findViewById(R.id.signup);

        sharedPrefs = getSharedPreferences("myPrefs", Context.MODE_PRIVATE);

        b1.setOnClickListener(view -> loginUser());

        b3.setOnClickListener(view -> registerUser());
    }

    private void registerUser() {
        String username = us.getText().toString().trim();
        String password = pas.getText().toString().trim();

        if (!username.isEmpty() && !password.isEmpty()) {
            SharedPreferences.Editor editor = sharedPrefs.edit();
            editor.putString("username", username);
            editor.putString("password", password);
            editor.apply();

            Toast.makeText(this, "تم التسجيل بنجاح", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "يرجى ملء اسم المستخدم وكلمة المرور", Toast.LENGTH_SHORT).show();
        }
    }

    private void loginUser() {
        String inputUsername = us.getText().toString().trim();
        String inputPassword = pas.getText().toString().trim();

        String savedUsername = sharedPrefs.getString("username", null);
        String savedPassword = sharedPrefs.getString("password", null);

        if (savedUsername == null || savedPassword == null) {
            Toast.makeText(this, "الرجاء التسجيل أولاً", Toast.LENGTH_SHORT).show();
            return;
        }

        if (inputUsername.equals(savedUsername) && inputPassword.equals(savedPassword)) {
            Toast.makeText(this, "تم تسجيل الدخول بنجاح", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, MainActivity3.class);
            startActivity(intent);
        } else {
            Toast.makeText(this, "اسم المستخدم أو كلمة المرور غير صحيحة", Toast.LENGTH_SHORT).show();
        }
    }
}