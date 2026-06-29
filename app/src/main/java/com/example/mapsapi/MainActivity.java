package com.example.mapsapi;

import android.graphics.Color;
import android.graphics.Point;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.Projection;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback
{
    GoogleMap mapa;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        SupportMapFragment mapFragment = (SupportMapFragment)
                getSupportFragmentManager()
                        .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

    }


    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mapa = googleMap;

        mapa.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
        mapa.getUiSettings().setZoomControlsEnabled(true);

        CameraUpdate camUpd1 =
            CameraUpdateFactory
                .newLatLngZoom(new LatLng(-1.0124930867845243, -79.46959740835403), 16);
        mapa.moveCamera(camUpd1);

        /*LatLng piramide = new LatLng(29.977225085187506, 31.132223377768998);

        CameraPosition camPos = new CameraPosition.Builder()
                .target(piramide)
                .zoom(18)
                .bearing(140)
                .tilt(67)
                .build();

        CameraUpdate camUpd3 =
                CameraUpdateFactory.newCameraPosition(camPos);

        mapa.animateCamera(camUpd3);*/



        PolylineOptions lineas = new
                PolylineOptions()
                .add(new LatLng(-1.0123053736524092, -79.4672477884611))
                .add(new LatLng(-1.0119621044714995, -79.47182900140106))
                .add(new LatLng(-1.0132171822377032, -79.47187728116273))
                .add(new LatLng(-1.013506815499331, -79.46733898356646))
                .add(new LatLng(-1.0123053736524092, -79.4672477884611));
        lineas.width(8);
        lineas.color(Color.RED);
        mapa.addPolyline(lineas);

        LatLng punto = new LatLng(-1.0124930867845243, -79.46959740835403);
            mapa.addMarker(new MarkerOptions().position(punto)
                .title("Universidad Tecnica Estatal de Quevedo UTEQ"));

    }
}