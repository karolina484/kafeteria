package com.ujd.kafeteria;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ujd.kafeteria.models.Location;
import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

public class LocationDetailActivity extends AppCompatActivity {

    private Location location;
    private String cafeName = "";
    private MapView mapView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Configuration.getInstance().setUserAgentValue(getPackageName());

        setContentView(R.layout.activity_location_detail);

        if (getIntent() != null) {
            if (getIntent().hasExtra("selected_location")) {
                location = (Location) getIntent().getSerializableExtra("selected_location");
            }
            if (getIntent().hasExtra("cafe_name")) {
                cafeName = getIntent().getStringExtra("cafe_name");
            }
        }

        if (location == null) {
            finish();
            return;
        }

        TextView locDetailName = findViewById(R.id.locDetailName);
        TextView locDetailAddress = findViewById(R.id.locDetailAddress);
        TextView locDetailHours = findViewById(R.id.locDetailHours);

        locDetailName.setText(location.getName());
        locDetailAddress.setText(location.getAddress());
        locDetailHours.setText(location.getOpeningHours());

        mapView = findViewById(R.id.mapView);
        mapView.setTileSource(TileSourceFactory.MAPNIK);

        mapView.getZoomController().setVisibility(org.osmdroid.views.CustomZoomButtonsController.Visibility.NEVER);
        mapView.setMultiTouchControls(true);

        IMapController mapController = mapView.getController();
        mapController.setZoom(16.5);
        GeoPoint cafePoint = new GeoPoint(location.getLatitude(), location.getLongitude());
        mapController.setCenter(cafePoint);

        Marker marker = new Marker(mapView);
        marker.setPosition(cafePoint);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marker.setTitle(cafeName);
        marker.setSnippet(location.getName());
        mapView.getOverlays().add(marker);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mapView != null) {
            mapView.onPause();
        }
    }
}
