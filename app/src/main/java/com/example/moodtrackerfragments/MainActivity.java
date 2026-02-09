package com.example.moodtrackerfragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private EditText etUsername;
    private BottomNavigationView bottomNav;

    private final HappyFragment happyFragment = new HappyFragment();
    private final NeutralFragment neutralFragment = new NeutralFragment();
    private final SadFragment sadFragment = new SadFragment();

    private Fragment currentFragment = happyFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.et_username);
        bottomNav = findViewById(R.id.bottom_navigation);

        SharedPreferences prefs = getSharedPreferences("MoodApp", Context.MODE_PRIVATE);
        String savedName = prefs.getString("USER_NAME", "");
        etUsername.setText(savedName);

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, happyFragment)
                    .commit();
        }

        etUsername.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String name = s.toString();
                prefs.edit().putString("USER_NAME", name).apply();
                updateCurrentFragment(name);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        bottomNav.setOnItemSelectedListener(item -> {
            int colorToSet = Color.WHITE;
            int id = item.getItemId();

            if (id == R.id.nav_happy) {
                currentFragment = happyFragment;
                colorToSet = Color.parseColor("#E8F5E9");
            } else if (id == R.id.nav_neutral) {
                currentFragment = neutralFragment;
                colorToSet = Color.parseColor("#F5F5F5");
            } else if (id == R.id.nav_sad) {
                currentFragment = sadFragment;
                colorToSet = Color.parseColor("#CFD8DC");
            }

            bottomNav.setBackgroundColor(colorToSet);

            getSupportFragmentManager().beginTransaction()
                    .setCustomAnimations(R.anim.fade_in, R.anim.fade_out)
                    .replace(R.id.fragment_container, currentFragment)
                    .commit();

            return true;
        });
    }

    private void updateCurrentFragment(String name) {
        if (currentFragment instanceof HappyFragment && currentFragment.isVisible()) {
            ((HappyFragment) currentFragment).updateName(name);
        } else if (currentFragment instanceof NeutralFragment && currentFragment.isVisible()) {
            ((NeutralFragment) currentFragment).updateName(name);
        } else if (currentFragment instanceof SadFragment && currentFragment.isVisible()) {
            ((SadFragment) currentFragment).updateName(name);
        }
    }
}