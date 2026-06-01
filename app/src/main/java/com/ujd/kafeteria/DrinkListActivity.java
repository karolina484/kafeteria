package com.ujd.kafeteria;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ujd.kafeteria.adapters.DrinkAdapter;
import com.ujd.kafeteria.models.Cafe;
import com.ujd.kafeteria.models.Drink;

public class DrinkListActivity extends AppCompatActivity {

    private Cafe cafe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_drink_list);

        if (getIntent() != null && getIntent().hasExtra("selected_cafe")) {
            cafe = (Cafe) getIntent().getSerializableExtra("selected_cafe");
        }

        if (cafe == null) {
            finish();
            return;
        }

        TextView lblDrinkTitle = findViewById(R.id.lblDrinkTitle);
        lblDrinkTitle.setText(getString(R.string.drinks_prefix) + cafe.getName());

        RecyclerView drinksRecyclerView = findViewById(R.id.drinksRecyclerView);
        drinksRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        DrinkAdapter adapter = new DrinkAdapter(cafe.getDrinks(), new DrinkAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Drink drink) {
                Intent intent = new Intent(DrinkListActivity.this, DrinkDetailActivity.class);
                intent.putExtra("selected_drink", drink);
                startActivity(intent);
            }
        });
        drinksRecyclerView.setAdapter(adapter);
    }
}
