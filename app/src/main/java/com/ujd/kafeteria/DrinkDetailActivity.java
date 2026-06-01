package com.ujd.kafeteria;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ujd.kafeteria.models.Drink;
import java.util.Locale;

public class DrinkDetailActivity extends AppCompatActivity {

    private Drink drink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_drink_detail);

        if (getIntent() != null && getIntent().hasExtra("selected_drink")) {
            drink = (Drink) getIntent().getSerializableExtra("selected_drink");
        }

        if (drink == null) {
            finish();
            return;
        }

        TextView drinkDetailName = findViewById(R.id.drinkDetailName);
        TextView drinkDetailPrice = findViewById(R.id.drinkDetailPrice);
        TextView drinkDetailDescription = findViewById(R.id.drinkDetailDescription);
        ImageView drinkDetailImage = findViewById(R.id.drinkDetailImage);
        View drinkDetailImageCard = findViewById(R.id.drinkDetailImageCard);

        drinkDetailName.setText(drink.getName());
        drinkDetailPrice.setText(String.format(Locale.getDefault(), "%.2f zł", drink.getPrice()));
        drinkDetailDescription.setText(drink.getDescription());

        int imageResId = getResources().getIdentifier(drink.getId(), "drawable", getPackageName());
        if (imageResId != 0) {
            drinkDetailImage.setImageResource(imageResId);
            drinkDetailImageCard.setVisibility(View.VISIBLE);
        } else {
            drinkDetailImageCard.setVisibility(View.GONE);
        }
    }
}
