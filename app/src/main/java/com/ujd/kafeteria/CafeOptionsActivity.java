package com.ujd.kafeteria;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ujd.kafeteria.adapters.OptionAdapter;
import com.ujd.kafeteria.models.Cafe;
import java.util.ArrayList;
import java.util.List;

public class CafeOptionsActivity extends AppCompatActivity {

    private Cafe cafe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cafe_options);

        if (getIntent() != null && getIntent().hasExtra("selected_cafe")) {
            cafe = (Cafe) getIntent().getSerializableExtra("selected_cafe");
        }

        if (cafe == null) {
            finish();
            return;
        }

        TextView cafeDetailName = findViewById(R.id.cafeDetailName);
        TextView cafeDetailDesc = findViewById(R.id.cafeDetailDesc);
        ImageView cafeDetailLogo = findViewById(R.id.cafeDetailLogo);

        cafeDetailName.setText(cafe.getName());
        cafeDetailDesc.setText(cafe.getDescription());
        cafeDetailLogo.setImageResource(cafe.getLogoDrawableId());

        List<String> options = new ArrayList<>();
        options.add(getString(R.string.drinks));
        options.add(getString(R.string.snacks));
        options.add(getString(R.string.location));

        RecyclerView optionsRecyclerView = findViewById(R.id.optionsRecyclerView);
        optionsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        OptionAdapter adapter = new OptionAdapter(options, new OptionAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position == 0) {
                    Intent intent = new Intent(CafeOptionsActivity.this, DrinkListActivity.class);
                    intent.putExtra("selected_cafe", cafe);
                    startActivity(intent);
                } else if (position == 1) {
                    Intent intent = new Intent(CafeOptionsActivity.this, SnackListActivity.class);
                    intent.putExtra("selected_cafe", cafe);
                    startActivity(intent);
                } else if (position == 2) {
                    if (cafe.getLocation() != null) {
                        Intent intent = new Intent(CafeOptionsActivity.this, LocationDetailActivity.class);
                        intent.putExtra("selected_location", cafe.getLocation());
                        intent.putExtra("cafe_name", cafe.getName());
                        startActivity(intent);
                    }
                }
            }
        });
        optionsRecyclerView.setAdapter(adapter);
    }
}
