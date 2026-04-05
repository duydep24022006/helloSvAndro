package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText edtMssv, edtPass;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtMssv = findViewById(R.id.edtMssv);
        edtPass = findViewById(R.id.edtPass);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String mssv = edtMssv.getText().toString().trim();
            String pass = edtPass.getText().toString().trim();

            if (mssv.isEmpty() || pass.isEmpty()) {
                Toast.makeText(MainActivity.this, "Vui lòng nhập MSSV và mật khẩu!", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(MainActivity.this, WelcomeActivity.class);
            intent.putExtra("MSSV", mssv);
            startActivity(intent);
        });
    }
}
