package com.example.panduanwisata;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private ViewPager viewPager;
    private PagerAdapter adapter;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewPager = findViewById(R.id.pager);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        adapter = new PagerAdapter(getSupportFragmentManager(), 3);
        viewPager.setAdapter(adapter);

        // Sinkron dari ViewPager ke BottomNavigation
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {}

            @Override
            public void onPageSelected(int position) {
                if (position == 0) {
                    bottomNavigationView.setSelectedItemId(R.id.item_home);
                } else if (position == 1) {
                    bottomNavigationView.setSelectedItemId(R.id.item_search);
                } else if (position == 2) {
                    bottomNavigationView.setSelectedItemId(R.id.item_kontak);
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {}
        });

        // Sinkron dari BottomNavigation ke ViewPager
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.item_home) {
                viewPager.setCurrentItem(0);
                return true;
            } else if (id == R.id.item_search) {
                viewPager.setCurrentItem(1);
                return true;
            } else if (id == R.id.item_kontak) {
                viewPager.setCurrentItem(2);
                return true;
            }
            return false;
        });
    }

    // Digunakan di Fragment agar bisa pindah halaman
    public void setCurrentTab(int position) {
        if (viewPager != null) {
            viewPager.setCurrentItem(position, true);

            if (bottomNavigationView != null) {
                if (position == 0) {
                    bottomNavigationView.setSelectedItemId(R.id.item_home);
                } else if (position == 1) {
                    bottomNavigationView.setSelectedItemId(R.id.item_search);
                } else if (position == 2) {
                    bottomNavigationView.setSelectedItemId(R.id.item_kontak);
                }
            }
        }
    }
}
