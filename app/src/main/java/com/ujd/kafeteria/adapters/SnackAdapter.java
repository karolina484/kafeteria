package com.ujd.kafeteria.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ujd.kafeteria.R;
import com.ujd.kafeteria.models.Snack;
import java.util.List;
import java.util.Locale;

public class SnackAdapter extends RecyclerView.Adapter<SnackAdapter.SnackViewHolder> {
    private final List<Snack> snacks;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Snack snack);
    }

    public SnackAdapter(List<Snack> snacks, OnItemClickListener listener) {
        this.snacks = snacks;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SnackViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_snack, parent, false);
        return new SnackViewHolder(view);
    }

    @Override
    public void onBindViewHolder(SnackViewHolder holder, int position) {
        Snack snack = snacks.get(position);
        holder.bind(snack, listener);
    }

    @Override
    public int getItemCount() {
        return snacks != null ? snacks.size() : 0;
    }

    public static class SnackViewHolder extends RecyclerView.ViewHolder {
        TextView snackName;
        TextView snackDescription;
        TextView snackPrice;
        ImageView snackIcon;

        public SnackViewHolder(View itemView) {
            super(itemView);
            snackName = itemView.findViewById(R.id.snackName);
            snackDescription = itemView.findViewById(R.id.snackDescription);
            snackPrice = itemView.findViewById(R.id.snackPrice);
            snackIcon = itemView.findViewById(R.id.snackIcon);
        }

        public void bind(final Snack snack, final OnItemClickListener listener) {
            snackName.setText(snack.getName());
            snackDescription.setText(snack.getDescription());
            snackPrice.setText(String.format(Locale.getDefault(), "%.2f zł", snack.getPrice()));
            snackIcon.setImageResource(snack.getIconDrawableId());
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onItemClick(snack);
                }
            });
        }
    }
}
