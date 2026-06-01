package com.ujd.kafeteria.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ujd.kafeteria.R;
import com.ujd.kafeteria.models.Drink;
import java.util.List;
import java.util.Locale;

public class DrinkAdapter extends RecyclerView.Adapter<DrinkAdapter.DrinkViewHolder> {
    private final List<Drink> drinks;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Drink drink);
    }

    public DrinkAdapter(List<Drink> drinks, OnItemClickListener listener) {
        this.drinks = drinks;
        this.listener = listener;
    }

    @NonNull
    @Override
    public DrinkViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_drink, parent, false);
        return new DrinkViewHolder(view);
    }

    @Override
    public void onBindViewHolder(DrinkViewHolder holder, int position) {
        Drink drink = drinks.get(position);
        holder.bind(drink, listener);
    }

    @Override
    public int getItemCount() {
        return drinks != null ? drinks.size() : 0;
    }

    public static class DrinkViewHolder extends RecyclerView.ViewHolder {
        TextView drinkName;
        TextView drinkDescription;
        TextView drinkPrice;
        ImageView drinkIcon;

        public DrinkViewHolder(View itemView) {
            super(itemView);
            drinkName = itemView.findViewById(R.id.drinkName);
            drinkDescription = itemView.findViewById(R.id.drinkDescription);
            drinkPrice = itemView.findViewById(R.id.drinkPrice);
            drinkIcon = itemView.findViewById(R.id.drinkIcon);
        }

        public void bind(final Drink drink, final OnItemClickListener listener) {
            drinkName.setText(drink.getName());
            drinkDescription.setText(drink.getDescription());
            drinkPrice.setText(String.format(Locale.getDefault(), "%.2f zł", drink.getPrice()));
            drinkIcon.setImageResource(drink.getIconDrawableId());
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onItemClick(drink);
                }
            });
        }
    }
}
