package edu.hrbeu.currentlocationdemo;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_REQUEST = 1001;
    private LocationManager locationManager;
    private TextView locationText;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        locationText = findViewById(R.id.label);

        String serviceString = Context.LOCATION_SERVICE;
        locationManager = (LocationManager) getSystemService(serviceString);

        // 检查运行时权限
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST);
        } else {
            startLocationUpdates();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startLocationUpdates();
            } else {
                locationText.setText("未授予位置权限，无法获取位置信息");
            }
        }
    }

    private void startLocationUpdates() {
        String provider = LocationManager.GPS_PROVIDER;
        try {
            Location location = locationManager.getLastKnownLocation(provider);
            getLocationInfo(location);
            locationManager.requestLocationUpdates(provider, 2000, 0, locationListener);
        } catch (SecurityException e) {
            locationText.setText("权限异常: " + e.getMessage());
        }
    }

    private void getLocationInfo(Location location) {
        String latLongInfo;
        if (location != null) {
            double lat = location.getLatitude();
            double lng = location.getLongitude();
            latLongInfo = "纬度: " + lat + "\n经度: " + lng;
        } else {
            latLongInfo = "无法获取位置";
        }
        locationText.setText("您当前的位置是:\n" + latLongInfo);
    }

    private final LocationListener locationListener = new LocationListener() {
        @Override
        public void onLocationChanged(@NonNull Location location) {
            getLocationInfo(location);
        }

        @Override
        public void onProviderDisabled(@NonNull String provider) {
            getLocationInfo(null);
        }

        @Override
        public void onProviderEnabled(@NonNull String provider) {
            // 不操作
        }

        @Override
        public void onStatusChanged(String provider, int status, Bundle extras) {
        }
    };
}
