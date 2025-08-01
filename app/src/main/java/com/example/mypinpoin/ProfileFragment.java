package com.example.mypinpoin;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.imageview.ShapeableImageView;

public class ProfileFragment extends Fragment {

    // Declare the view variables
    private ShapeableImageView profileImageView;
    private TextView usernameTextView;
    private LinearLayout appSettingsLayout;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize the views using their IDs from the XML file
        profileImageView = view.findViewById(R.id.profile_image_view);
        usernameTextView = view.findViewById(R.id.username_text_view);
        appSettingsLayout = view.findViewById(R.id.app_settings_layout);

        // --- Set User Data ---
        // You can set the user's name and profile picture here
        // This data would typically come from a database or user account
        usernameTextView.setText("Pin Poin User");
        profileImageView.setImageResource(R.drawable.profile_pic);


        // --- Set Click Listener for Settings ---
        appSettingsLayout.setOnClickListener(v -> {
            // This code runs when the user taps on "App Settings"
            // You can replace this Toast with navigation to a new screen
            Toast.makeText(getContext(), "App Settings Clicked", Toast.LENGTH_SHORT).show();
        });
    }
}