package com.ujd.kafeteria;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ujd.kafeteria.models.Snack;
import java.util.Locale;

public class SnackDetailActivity extends AppCompatActivity {

    private Snack snack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_snack_detail);

        if (getIntent() != null && getIntent().hasExtra("selected_snack")) {
            snack = (Snack) getIntent().getSerializableExtra("selected_snack");
        }

        if (snack == null) {
            finish();
            return;
        }

        TextView snackDetailName = findViewById(R.id.snackDetailName);
        TextView snackDetailPrice = findViewById(R.id.snackDetailPrice);
        TextView snackDetailDescription = findViewById(R.id.snackDetailDescription);
        ImageView snackDetailImage = findViewById(R.id.snackDetailImage);
        View snackDetailImageCard = findViewById(R.id.snackDetailImageCard);

        snackDetailName.setText(snack.getName());
        snackDetailPrice.setText(String.format(Locale.getDefault(), "%.2f zł", snack.getPrice()));
        snackDetailDescription.setText(snack.getDescription());

        int imageResId = getResources().getIdentifier(snack.getId(), "drawable", getPackageName());
        if (imageResId != 0) {
            snackDetailImage.setImageResource(imageResId);
            snackDetailImageCard.setVisibility(View.VISIBLE);
        } else {
            snackDetailImageCard.setVisibility(View.GONE);
        }
    }
}
