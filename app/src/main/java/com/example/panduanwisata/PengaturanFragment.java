package com.example.panduanwisata;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;

public class PengaturanFragment extends Fragment {

    private Switch switchTema, switchNotifikasi;
    private TextView tvBahasa;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_pengaturan, container, false);

        switchTema       = view.findViewById(R.id.switch_tema);
        switchNotifikasi = view.findViewById(R.id.switch_notifikasi);
        tvBahasa         = view.findViewById(R.id.tv_bahasa);

        // Load preferensi tema
        SharedPreferences prefs = requireActivity()
                .getSharedPreferences("settings", getContext().MODE_PRIVATE);
        boolean isNightMode = prefs.getBoolean("night_mode", false);
        switchTema.setChecked(isNightMode);

        // Listener switch Tema
        switchTema.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("night_mode", isChecked).apply();

            AppCompatDelegate.setDefaultNightMode(
                    isChecked
                            ? AppCompatDelegate.MODE_NIGHT_YES
                            : AppCompatDelegate.MODE_NIGHT_NO
            );
        });

        // Listener switch Notifikasi
        switchNotifikasi.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String msg = isChecked
                    ? "Notifikasi diaktifkan"
                    : "Notifikasi dinonaktifkan";
            Toast.makeText(getContext(), msg, Toast.LENGTH_SHORT).show();
        });

        // Klik Bahasa
        tvBahasa.setOnClickListener(v ->
                Toast.makeText(getContext(),
                        "Ganti bahasa coming soon 😘",
                        Toast.LENGTH_SHORT
                ).show()
        );

        return view;
    }
}
