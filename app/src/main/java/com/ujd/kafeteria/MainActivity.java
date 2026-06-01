package com.ujd.kafeteria;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ujd.kafeteria.adapters.CafeAdapter;
import com.ujd.kafeteria.models.Cafe;
import com.ujd.kafeteria.models.CafeDataProvider;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final List<Cafe> cafes = CafeDataProvider.getCafes();

        RecyclerView cafesRecyclerView = findViewById(R.id.cafesRecyclerView);
        cafesRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        CafeAdapter adapter = new CafeAdapter(cafes, new CafeAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Cafe cafe) {
                Intent intent = new Intent(MainActivity.this, CafeOptionsActivity.class);
                intent.putExtra("selected_cafe", cafe);
                startActivity(intent);
            }
        });
        cafesRecyclerView.setAdapter(adapter);
    }
}