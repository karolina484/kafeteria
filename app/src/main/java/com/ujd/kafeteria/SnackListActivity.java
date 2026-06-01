package com.ujd.kafeteria;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ujd.kafeteria.adapters.SnackAdapter;
import com.ujd.kafeteria.models.Cafe;
import com.ujd.kafeteria.models.Snack;

public class SnackListActivity extends AppCompatActivity {

    private Cafe cafe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_snack_list);

        if (getIntent() != null && getIntent().hasExtra("selected_cafe")) {
            cafe = (Cafe) getIntent().getSerializableExtra("selected_cafe");
        }

        if (cafe == null) {
            finish();
            return;
        }

        TextView lblSnackTitle = findViewById(R.id.lblSnackTitle);
        lblSnackTitle.setText(getString(R.string.snacks_prefix) + cafe.getName());

        RecyclerView snacksRecyclerView = findViewById(R.id.snacksRecyclerView);
        snacksRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        SnackAdapter adapter = new SnackAdapter(cafe.getSnacks(), new SnackAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Snack snack) {
                Intent intent = new Intent(SnackListActivity.this, SnackDetailActivity.class);
                intent.putExtra("selected_snack", snack);
                startActivity(intent);
            }
        });
        snacksRecyclerView.setAdapter(adapter);
    }
}
