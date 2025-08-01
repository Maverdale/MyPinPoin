package com.example.mypinpoin;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import com.mapbox.maps.plugin.animation.MapAnimationOptions;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin;

import java.util.Locale;

import static com.mapbox.maps.plugin.animation.CameraAnimationsUtils.getCamera;
import static com.mapbox.maps.plugin.locationcomponent.LocationComponentUtils.getLocationComponent;


public class NavigationFragment extends Fragment {

    private MapView mapView;
    private MapboxMap mapboxMap;
    private Point lastKnownLocation;
    private TextView gpsCoordinatesTextView;
    private FloatingActionButton focusLocationButton;
    private FloatingActionButton zoomInButton;
    private FloatingActionButton zoomOutButton;
    private CameraAnimationsPlugin cameraPlugin;

    private final ActivityResultCallback<Boolean> permissionResultCallback = isGranted -> {
        if (isGranted) {
            Toast.makeText(getContext(), "Permission granted", Toast.LENGTH_SHORT).show();
            initializeLocationComponent();
            focusOnUserLocation();
        } else {
            Toast.makeText(getContext(), "Location permission denied", Toast.LENGTH_SHORT).show();
        }
    };

    private final ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), permissionResultCallback);

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_navigation, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mapView = view.findViewById(R.id.mapView);
        focusLocationButton = view.findViewById(R.id.focuslocation);
        gpsCoordinatesTextView = view.findViewById(R.id.gpsCoordinatesTextView);
        zoomInButton = view.findViewById(R.id.zoomInButton);
        zoomOutButton = view.findViewById(R.id.zoomOutButton);

        mapboxMap = mapView.getMapboxMap();
        cameraPlugin = getCamera(mapView);

        mapboxMap.loadStyleUri(Style.DARK, style -> {
            if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                initializeLocationComponent();
            }
        });

        setupButtonClickListeners();
    }

    private void setupButtonClickListeners() {
        focusLocationButton.setOnClickListener(v -> checkLocationPermission());

        zoomInButton.setOnClickListener(v -> {
            double currentZoom = mapboxMap.getCameraState().getZoom();
            // Corrected: Add null as the third argument
            cameraPlugin.easeTo(
                    new CameraOptions.Builder().zoom(currentZoom + 1.0).build(),
                    new MapAnimationOptions.Builder().duration(300).build(),
                    null
            );
        });

        zoomOutButton.setOnClickListener(v -> {
            double currentZoom = mapboxMap.getCameraState().getZoom();
            // Corrected: Add null as the third argument
            cameraPlugin.easeTo(
                    new CameraOptions.Builder().zoom(currentZoom - 1.0).build(),
                    new MapAnimationOptions.Builder().duration(300).build(),
                    null
            );
        });
    }

    private void initializeLocationComponent() {
        LocationComponentPlugin locationComponentPlugin = getLocationComponent(mapView);
        locationComponentPlugin.setEnabled(true);
        locationComponentPlugin.addOnIndicatorPositionChangedListener(point -> {
            lastKnownLocation = point;
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    String lat = String.format(Locale.US, "Lat: %.6f", point.latitude());
                    String lon = String.format(Locale.US, "Lon: %.6f", point.longitude());
                    gpsCoordinatesTextView.setText(lat + "\n" + lon);
                });
            }
        });
    }

    private void checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            focusOnUserLocation();
        } else {
            requestPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION);
        }
    }

    private void focusOnUserLocation() {
        if (lastKnownLocation != null) {
            // Corrected: Add null as the third argument
            cameraPlugin.easeTo(
                    new CameraOptions.Builder()
                            .center(lastKnownLocation)
                            .zoom(14.0)
                            .build(),
                    new MapAnimationOptions.Builder().duration(1000).build(),
                    null
            );
        } else {
            Toast.makeText(getContext(), "Location not yet available. Please wait a moment and try again.", Toast.LENGTH_SHORT).show();
        }
    }

    // --- MapView Lifecycle Management ---
    @Override
    public void onStart() {
        super.onStart();
        if (mapView != null) {
            mapView.onStart();
        }
    }

    @Override
    public void onStop() {
        super.onStop();
        if (mapView != null) {
            mapView.onStop();
        }
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        if (mapView != null) {
            mapView.onLowMemory();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mapView != null) {
            mapView.onDestroy();
        }
    }
}