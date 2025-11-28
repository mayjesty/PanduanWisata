package com.example.panduanwisata;

public class WisataModel {
    private String nama;
    private String deskripsi;
    private int gambar;
    private String link;

    // Constructor
    public WisataModel(String nama, String deskripsi, int gambar, String link) {
        this.nama = nama;
        this.deskripsi = deskripsi;
        this.gambar = gambar;
        this.link = link;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public int getGambar() {
        return gambar;
    }

    public String getLink() {
        return link;
    }
}
