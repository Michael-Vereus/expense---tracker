package com.mika.expensetracker;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.mika.expensetracker.fragment.DashboardFragment;
import com.mika.expensetracker.fragment.ProfileFragment;
import com.mika.expensetracker.fragment.HomeFragment;

public class MainActivity extends AppCompatActivity {

    private HomeFragment homeFragment;
    private DashboardFragment dashboardFragment;
    private ProfileFragment profileFragment;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        homeFragment      = new HomeFragment();
        dashboardFragment = new DashboardFragment();
        profileFragment   = new ProfileFragment();

        /// navbar loading
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_nav);

        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .add(R.id.fragment_container, homeFragment,      "home")
                    .add(R.id.fragment_container, dashboardFragment, "dashboard")
                    .add(R.id.fragment_container, profileFragment,   "profile")
                    .hide(dashboardFragment)
                    .hide(profileFragment)
                    .commit();
        }
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            hideAll();

            if (id == R.id.nav_home) {
                getSupportFragmentManager().beginTransaction()
                        .show(homeFragment).commit();
            } else if (id == R.id.nav_dashboard) {
                getSupportFragmentManager().beginTransaction()
                        .show(dashboardFragment).commit();
            } else if (id == R.id.nav_profile) {
                getSupportFragmentManager().beginTransaction()
                        .show(profileFragment).commit();
            } else {
                return false;
            }
            return true;
        });

    }
    private void hideAll() {
        getSupportFragmentManager().beginTransaction()
                .hide(homeFragment)
                .hide(dashboardFragment)
                .hide(profileFragment)
                .commit();
    }
}