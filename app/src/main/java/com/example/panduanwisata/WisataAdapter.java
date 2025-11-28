package com.example.panduanwisata;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class WisataAdapter extends RecyclerView.Adapter<WisataAdapter.ViewHolder> implements Filterable {

    private Context context;
    private List<WisataModel> wisataList;
    private List<WisataModel> wisataListFull;

    public WisataAdapter(Context context, List<WisataModel> wisataList) {
        this.context = context;
        this.wisataList = wisataList;
        this.wisataListFull = new ArrayList<>(wisataList);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_wisata, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        WisataModel item = wisataList.get(position);
        holder.textNama.setText(item.getNama());
        holder.textDeskripsi.setText(item.getDeskripsi());
        holder.imageView.setImageResource(item.getGambar());

        // Hanya tombol "Lihat Peta" yang membuka link Google Maps
        holder.btnMaps.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(item.getLink()));
            intent.setPackage("com.google.android.apps.maps");
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            } else {
                // Jika Google Maps tidak tersedia, buka di browser
                context.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(item.getLink())));
            }
        });
    }

    @Override
    public int getItemCount() {
        return wisataList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textNama, textDeskripsi;
        ImageView imageView;
        Button btnMaps;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textNama = itemView.findViewById(R.id.textNama);
            textDeskripsi = itemView.findViewById(R.id.textDeskripsi);
            imageView = itemView.findViewById(R.id.imageWisata);
            btnMaps = itemView.findViewById(R.id.btnMaps);
        }
    }

    @Override
    public Filter getFilter() {
        return wisataFilter;
    }

    private final Filter wisataFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<WisataModel> filteredList = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                filteredList.addAll(wisataListFull);
            } else {
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (WisataModel item : wisataListFull) {
                    if (item.getNama().toLowerCase().contains(filterPattern)) {
                        filteredList.add(item);
                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            wisataList.clear();
            wisataList.addAll((List<WisataModel>) results.values);
            notifyDataSetChanged();
        }
    };

    public void filter(String text) {
        getFilter().filter(text);
    }
}
