package com.example.panduanwisata;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HalamanBerandaFragment extends Fragment {

    public HalamanBerandaFragment() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_beranda, container, false);

        Button btnWisata = view.findViewById(R.id.btn_wisata);
        Button btnKontak = view.findViewById(R.id.btn_kontak);

        btnWisata.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).setCurrentTab(1); // pindah ke tab 2 (index 1)
            }
        });

        btnKontak.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).setCurrentTab(2); // pindah ke tab 3 (index 2)
            }
        });

        return view;
    }
}
