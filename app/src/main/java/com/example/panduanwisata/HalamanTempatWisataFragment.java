package com.example.panduanwisata;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class HalamanTempatWisataFragment extends Fragment {

    private WisataAdapter adapter;
    private List<WisataModel> wisataList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tempat_wisata, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerWisata);
        EditText searchBar = view.findViewById(R.id.searchBar);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        wisataList = new ArrayList<>();

        wisataList.add(new WisataModel("Raja Ampat",
                "Surga bawah laut di Papua Barat.",
                R.drawable.raja_ampat,
                "https://maps.google.com/?q=Raja+Ampat"));
        wisataList.add(new WisataModel("Danau Toba",
                "Danau vulkanik terbesar dengan pulau Samosir.",
                R.drawable.danau_toba,
                "https://maps.google.com/?q=Danau+Toba"));
        wisataList.add(new WisataModel("Gunung Bromo",
                "Gunung berapi aktif dengan sunrise indah.",
                R.drawable.gunung_bromo,
                "https://maps.google.com/?q=Gunung+Bromo"));
        wisataList.add(new WisataModel("Candi Borobudur",
                "Candi Buddha terbesar di dunia.",
                R.drawable.candi_borobudur,
                "https://maps.google.com/?q=Candi+Borobudur"));
        wisataList.add(new WisataModel("Labuan Bajo",
                "Gerbang menuju Taman Nasional Komodo.",
                R.drawable.labuan_bajo,
                "https://maps.google.com/?q=Labuan+Bajo"));
        wisataList.add(new WisataModel("Telaga Menjer",
                "Keindahan telaga dengan pemandangan bukit dan Gunung Prau.",
                R.drawable.telaga_menjer,
                "https://maps.google.com/?q=Telaga+Menjer"));
        wisataList.add(new WisataModel("Kawah Sikidang",
                "Kawah yang aktif namun menjadi tempat wisata yang ramai di Wonosobo.",
                R.drawable.kawah_sikidang,
                "https://maps.google.com/?q=Kawah+Sikidang"));
        wisataList.add(new WisataModel("Kawah Ijen",
                "Gunung dengan api biru dan danau asam.",
                R.drawable.kawah_ijen,
                "https://maps.google.com/?q=Kawah+Ijen"));
        wisataList.add(new WisataModel("Obelix Sea View",
                "Cafe dengan pertunjukan anoman dan disuguhi pemandangan pantai.",
                R.drawable.obelix_seaview,
                "https://maps.google.com/?q=Obelix+Sea+View+Cafe"));
        wisataList.add(new WisataModel("Gili Trawangan",
                "Pulau kecil dengan pantai pasir putih.",
                R.drawable.gili_trawangan,
                "https://maps.google.com/?q=Gili+Trawangan"));
        wisataList.add(new WisataModel("Bukit Shoka",
                "Bukit dengan pemandangan langsung ke pantai Parangtritis.",
                R.drawable.bukit_shoka,
                "https://maps.google.com/?q=Bukit+Shoka"));
        wisataList.add(new WisataModel("Danau Kelimutu",
                "Danau kawah tiga warna.",
                R.drawable.danau_kalimutu,
                "https://maps.google.com/?q=Danau+Kelimutu"));
        wisataList.add(new WisataModel("Sumba",
                "Pulau dengan pantai eksotis.",
                R.drawable.sumba,
                "https://maps.google.com/?q=Pulau+Sumba"));
        wisataList.add(new WisataModel("Bintan",
                "Pulau dengan resor mewah.",
                R.drawable.bintan,
                "https://maps.google.com/?q=Pulau+Bintan"));
        wisataList.add(new WisataModel("Wakatobi",
                "Taman laut dengan keanekaragaman hayati.",
                R.drawable.wakatobi,
                "https://maps.google.com/?q=Wakatobi"));
        wisataList.add(new WisataModel("Derawan",
                "Pulau tropis untuk diving.",
                R.drawable.derawan,
                "https://maps.google.com/?q=Pulau+Derawan"));
        wisataList.add(new WisataModel("Dieng Plateau",
                "Kawah, candi, dan udara dingin.",
                R.drawable.dieng,
                "https://maps.google.com/?q=Dieng+Plateau"));
        wisataList.add(new WisataModel("Bukit Tinggi",
                "Kota sejuk dengan Jam Gadang.",
                R.drawable.bukit_tinggi,
                "https://maps.google.com/?q=Bukit+Tinggi"));
        wisataList.add(new WisataModel("Parangtritis",
                "Pantai di Yogyakarta.",
                R.drawable.parangtritis,
                "https://maps.google.com/?q=Pantai+Parangtritis"));
        wisataList.add(new WisataModel("Pink Beach",
                "Pantai berpasir merah muda.",
                R.drawable.pink_beach,
                "https://maps.google.com/?q=Pantai+Pink+Lombok"));

        adapter = new WisataAdapter(getContext(), wisataList);
        recyclerView.setAdapter(adapter);

        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        return view;
    }
}
