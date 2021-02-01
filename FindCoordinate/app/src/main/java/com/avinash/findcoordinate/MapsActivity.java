package com.avinash.findcoordinate;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.FragmentActivity;

import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapsActivity extends FragmentActivity implements OnMapReadyCallback , GoogleMap.OnMarkerDragListener{

    double lati =28.7041, longi = 77.1025;
    private  LatLng del=new LatLng(lati, longi);
    private Marker markerdel;
    private Boolean visibleflag=true;
    private GoogleMap mMap;
    private Button btnmarker;
    private TextView latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);
        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
        btnmarker= (Button) findViewById(R.id.btnmarker);
        btnmarker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                latitude = findViewById(R.id.latitude);
                longitude = findViewById(R.id.longitude);
                lati = Double.parseDouble(latitude.getText().toString());
                longi = Double.parseDouble(longitude.getText().toString());
                onMapReady(mMap);
                markerdel.setVisible(visibleflag);
            }
        });
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        //mMap = googleMap;
        mMap = googleMap;
        mMap.setOnMarkerDragListener(this);
        mMap.setOnMarkerDragListener(this);// to respond marker drag event
        markerdel=mMap.addMarker(new MarkerOptions().position(del).visible(false).title("Latitude  Longitude").snippet(lati+"  "+longi));
        markerdel.setDraggable(true);
        CameraPosition.Builder cpb=new CameraPosition.Builder();
        cpb.zoom(4);
        cpb.target(del);
        CameraPosition cp=cpb.build();
        CameraUpdate cu=CameraUpdateFactory.newCameraPosition(cp);
        mMap.moveCamera(cu);

    }

    @Override
    public void onMarkerDragStart(Marker marker) {

    }

    @Override
    public void onMarkerDrag(Marker marker) {

    }

    @Override
    public void onMarkerDragEnd(Marker marker) {
        String s=marker.getPosition().latitude+" , "+marker.getPosition().longitude;
        Toast.makeText(this, s, Toast.LENGTH_SHORT).show();
        latitude.setText(marker.getPosition().latitude+"");
        longitude.setText(marker.getPosition().longitude+"");
    }
}
