package com.example.mypinpoin;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.activity.OnBackPressedCallback;

public class MainActivity extends AppCompatActivity {

    Button button1;
    LinearLayout mLinearLayout;
    AnimationDrawable animationDrawable;

    EditText username;
    EditText password;
    Button loginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            username = findViewById(R.id.username);
            password = findViewById(R.id.Passwords);
            loginButton = findViewById(R.id.LoginButton);
            loginButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (username.getText().toString().equals("user") && password.getText().toString().equals("1234")) {
                        Toast.makeText(MainActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();
                        Intent  intent=new Intent(MainActivity.this, MainActivityHome.class);
                        startActivities(new Intent[]{intent}, null);
                        finish();
                    } if (username.getText().toString().equals("user") && !password.getText().toString().equals("1234")) {
                        Toast.makeText(MainActivity.this, "Password  incorrect", Toast.LENGTH_SHORT).show();
                    } if (!username.getText().toString().equals("user") && !password.getText().toString().equals("1234")) {
                        Toast.makeText(MainActivity.this, "Username incorrect", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(MainActivity.this, "Create New Account ?", Toast.LENGTH_SHORT).show();
                    }

                }
            });

            getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
                @Override
                public void handleOnBackPressed() {

                    AlertDialog.Builder alertdialogBuilder = new AlertDialog.Builder(MainActivity.this);
                    alertdialogBuilder.setMessage("Are you sure you want to exit?");
                    alertdialogBuilder.setCancelable(true)
                            .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    finishAndRemoveTask();
                                }
                            })
                            .setNegativeButton("No", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    dialog.cancel();
                                }
                            });
                    AlertDialog alertDialog = alertdialogBuilder.create();
                    alertDialog.show();
                }
            });

            return insets;
        });
        RelativeLayout relativeLayout = findViewById(R.id.main);

        button1 = findViewById(R.id.CreateAKNButton);
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent  intent=new Intent(MainActivity.this, MainActivitySetup.class);
                startActivities(new Intent[]{intent}, null);
                finish();
            }
        });

    }
}