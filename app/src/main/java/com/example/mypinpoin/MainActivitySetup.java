package com.example.mypinpoin;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import android.widget.DatePicker;
import android.widget.Toast;

import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import androidx.activity.OnBackPressedCallback;
import java.util.Calendar;


public class MainActivitySetup extends AppCompatActivity {

    ImageView imageView;
    FloatingActionButton buttonpicker;
    Button button2;

    EditText username;
    EditText password;

    EditText Email;

    Button signupButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_setup);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            username = findViewById(R.id.username);
            password = findViewById(R.id.Passwords);
            Email = findViewById(R.id.email);

            signupButton = findViewById(R.id.CreateACCButton);
            signupButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (username.getText().toString().isEmpty() || password.getText().toString().isEmpty() || Email.getText().toString().isEmpty()) {
                        Toast.makeText(MainActivitySetup.this, "Please fill all fields !", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(MainActivitySetup.this, "Account Created Successfully!", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(MainActivitySetup.this, MainActivityHome.class);
                        startActivities(new Intent[]{intent}, null);
                        finish();
                    }
                }
            });

            getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
                @Override
                public void handleOnBackPressed() {

                    AlertDialog.Builder alertdialogBuilder = new AlertDialog.Builder(MainActivitySetup.this);
                    alertdialogBuilder.setMessage("Are you sure you want to Quit?");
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

        DatePicker datePicker = findViewById(R.id.datePicker);
        Calendar today = Calendar.getInstance();

        datePicker.init(
            today.get(Calendar.YEAR),
            today.get(Calendar.MONTH),
            today.get(Calendar.DAY_OF_MONTH),
            new DatePicker.OnDateChangedListener() {
                @Override
                public void onDateChanged(DatePicker view, int year, int monthOfYear, int dayOfMonth)
                {
                    String msg = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year;
                    // Handle date change
                    Toast.makeText(MainActivitySetup.this, msg, Toast.LENGTH_SHORT).show();}
            }
        );
        button2 = findViewById(R.id.backtologin);
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent=new Intent(MainActivitySetup.this, MainActivity.class);
                startActivities(new Intent[]{intent}, null);
                finish();
            }
        });
        imageView = findViewById(R.id.profileImage);
        buttonpicker = findViewById(R.id.floatingActionButton);
        buttonpicker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ImagePicker.with(MainActivitySetup.this)
                        .cropSquare()
                        .compress(1024)
                        .maxResultSize(1080, 1080)
                        .start();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
        Uri uri = data.getData();
        imageView.setImageURI(uri);
        } else if (resultCode == ImagePicker.RESULT_ERROR) {
            Toast.makeText(this, ImagePicker.getError(data), Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Task Cancelled", Toast.LENGTH_SHORT).show();
        }
    }
}