package com.example.panduanwisata;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

public class PagerAdapter extends FragmentPagerAdapter {
    private int numOfTabs;

    public PagerAdapter(@NonNull FragmentManager fm, int numOfTabs) {
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
        this.numOfTabs = numOfTabs;
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        if (position == 0) {
            return new HalamanBerandaFragment();
        } else if (position == 1) {
            return new HalamanTempatWisataFragment();
        } else if (position == 2) {
            return new HalamanKontakFragment();
        } else {
            return new Fragment(); // fallback jika posisi tidak dikenal
        }
    }

    @Override
    public int getCount() {
        return numOfTabs;
    }
}
