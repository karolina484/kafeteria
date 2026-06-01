package com.ujd.kafeteria.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ujd.kafeteria.R;
import java.util.List;

public class OptionAdapter extends RecyclerView.Adapter<OptionAdapter.OptionViewHolder> {
    private final List<String> options;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public OptionAdapter(List<String> options, OnItemClickListener listener) {
        this.options = options;
        this.listener = listener;
    }

    @NonNull
    @Override
    public OptionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_option, parent, false);
        return new OptionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(OptionViewHolder holder, int position) {
        String option = options.get(position);
        holder.bind(option, position, listener);
    }

    @Override
    public int getItemCount() {
        return options != null ? options.size() : 0;
    }

    public static class OptionViewHolder extends RecyclerView.ViewHolder {
        TextView optionText;

        public OptionViewHolder(View itemView) {
            super(itemView);
            optionText = itemView.findViewById(android.R.id.text1);
        }

        public void bind(final String option, final int position, final OnItemClickListener listener) {
            optionText.setText(option);

            if (position == 0) {
                optionText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.coffe_icon_2, 0);
            } else if (position == 1) {
                optionText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.food_icon, 0);
            } else if (position == 2) {
                optionText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.pin_icon, 0);
            }
            
            optionText.setCompoundDrawablePadding(24);
            
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onItemClick(position);
                }
            });
        }
    }
}
