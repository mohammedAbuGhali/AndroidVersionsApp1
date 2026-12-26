package com.example.androidversionsapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(AndroidVersion androidVersion);
    }

    private List<AndroidVersion> versionList;
    private final OnItemClickListener listener;

    public AndroidVersionAdapter(List<AndroidVersion> versionList, OnItemClickListener listener) {
        this.versionList = versionList;
        this.listener = listener;
    }

    public void updateList(List<AndroidVersion> newList) {
        this.versionList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AndroidVersion version = versionList.get(position);
        Context context = holder.itemView.getContext();

        holder.tvCodeName.setText(version.getCodeName());
        holder.tvVersion.setText(version.getVersion());
        holder.ivLogo.setImageResource(version.getImageResId());

        // Alternate row background colors for better readability
        if (position % 2 == 0) {
            holder.cardView.setCardBackgroundColor(ContextCompat.getColor(context, R.color.card_even));
        } else {
            holder.cardView.setCardBackgroundColor(ContextCompat.getColor(context, R.color.card_odd));
        }

        // Item click listener
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(version);
            }
        });
    }

    @Override
    public int getItemCount() {
        return versionList != null ? versionList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView ivLogo;
        TextView tvCodeName;
        TextView tvVersion;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            ivLogo = itemView.findViewById(R.id.ivLogo);
            tvCodeName = itemView.findViewById(R.id.tvCodeName);
            tvVersion = itemView.findViewById(R.id.tvVersion);
        }
    }
}
