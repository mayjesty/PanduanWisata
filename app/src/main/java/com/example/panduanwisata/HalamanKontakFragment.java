package com.example.panduanwisata;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HalamanKontakFragment extends Fragment {

    private EditText etNama, etSubjek, etSaran;
    private Button btnKirim;

    public HalamanKontakFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_kontak, container, false);

        // Inisialisasi view
        etNama = view.findViewById(R.id.et_nama);
        etSubjek = view.findViewById(R.id.et_subjek);
        etSaran = view.findViewById(R.id.et_saran);
        btnKirim = view.findViewById(R.id.btn_kirim_pesan);

        btnKirim.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String subjek = etSubjek.getText().toString().trim();
            String saran = etSaran.getText().toString().trim();

            if (TextUtils.isEmpty(nama) || TextUtils.isEmpty(subjek) || TextUtils.isEmpty(saran)) {
                Toast.makeText(getActivity(), "Harap isi semua kolom terlebih dahulu.", Toast.LENGTH_SHORT).show();
            } else {
                Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
                emailIntent.setData(Uri.parse("mailto:info@explorenusantara.id")); // ganti sesuai email tujuanmu
                emailIntent.putExtra(Intent.EXTRA_SUBJECT, subjek);
                emailIntent.putExtra(Intent.EXTRA_TEXT,
                        "Nama: " + nama + "\n\nSaran:\n" + saran);

                try {
                    startActivity(Intent.createChooser(emailIntent, "Kirim email menggunakan..."));
                } catch (android.content.ActivityNotFoundException ex) {
                    Toast.makeText(getActivity(), "Tidak ada aplikasi email terpasang.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        return view;
    }
}
