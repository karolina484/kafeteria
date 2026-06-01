package com.ujd.kafeteria.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ujd.kafeteria.R;
import com.ujd.kafeteria.models.Cafe;
import java.util.List;

public class CafeAdapter extends RecyclerView.Adapter<CafeAdapter.CafeViewHolder> {
    private final List<Cafe> cafes;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Cafe cafe);
    }

    public CafeAdapter(List<Cafe> cafes, OnItemClickListener listener) {
        this.cafes = cafes;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CafeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cafe, parent, false);
        return new CafeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(CafeViewHolder holder, int position) {
        Cafe cafe = cafes.get(position);
        holder.bind(cafe, listener);
    }

    @Override
    public int getItemCount() {
        return cafes != null ? cafes.size() : 0;
    }

    public static class CafeViewHolder extends RecyclerView.ViewHolder {
        TextView cafeName;
        TextView cafeDescription;
        ImageView cafeLogo;

        public CafeViewHolder(View itemView) {
            super(itemView);
            cafeName = itemView.findViewById(R.id.cafeName);
            cafeDescription = itemView.findViewById(R.id.cafeDescription);
            cafeLogo = itemView.findViewById(R.id.cafeLogo);
        }

        public void bind(final Cafe cafe, final OnItemClickListener listener) {
            cafeName.setText(cafe.getName());
            cafeDescription.setText(cafe.getDescription());
            cafeLogo.setImageResource(cafe.getLogoDrawableId());
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onItemClick(cafe);
                }
            });
        }
    }
}
