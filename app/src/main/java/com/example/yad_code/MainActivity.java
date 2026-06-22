package com.example.yad_code;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import com.example.yad_code.ui.codedetail.CodeDetailFragment;
import com.example.yad_code.ui.favorites.FavoritesFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity implements CodeFragment.OnCodeItemClickListener {

    @Override
    public void onCodeItemClick(CodeItem codeItem) {

        CodeDetailFragment fragment =
                CodeDetailFragment.newInstance(codeItem);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
    private BottomNavigationView bottomNavigationView;

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.bottom_nav_menu, menu);
        return true;
    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.nav_dark_mode) {

            if (AppCompatDelegate.getDefaultNightMode()
                    == AppCompatDelegate.MODE_NIGHT_YES) {

                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_NO);

            } else {

                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_YES);
            }

            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Load the default fragment (HomeFragment)
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }



        MenuItem darkItem =
                bottomNavigationView.getMenu()
                        .findItem(R.id.nav_dark_mode);

        if (AppCompatDelegate.getDefaultNightMode()
                == AppCompatDelegate.MODE_NIGHT_YES) {

            darkItem.setIcon(R.drawable.light_mode);

        } else {

            darkItem.setIcon(R.drawable.dark_mode);
        }
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            Fragment fragment = null;
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) { // ID برای HomeFragment
                fragment = new HomeFragment();

            } else if (itemId == R.id.nav_favorites) { // ID برای FavoritesFragment
                fragment = new FavoritesFragment();

            }

            else if(itemId == R.id.navigation_search){
                fragment = new SearchFragment();;
            }

            else if (itemId == R.id.nav_dark_mode) {

                if (AppCompatDelegate.getDefaultNightMode()
                        == AppCompatDelegate.MODE_NIGHT_YES) {

                    switchThemeWithFade(AppCompatDelegate.MODE_NIGHT_NO);

                } else {

                    switchThemeWithFade(AppCompatDelegate.MODE_NIGHT_YES);
                }

                return true;
            }


            // می‌توانید موارد دیگری را برای آیتم‌های دیگر ناوبری اضافه کنید
            // else if (itemId == R.id.nav_some_other_item) {
            //     fragment = new SomeOtherFragment();
            // }

            if (fragment != null) {
                loadFragment(fragment);
                return true; // Indicate that the item selection was handled
            }
            return false; // Indicate that the item selection was not handled
        });
    }

    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager().popBackStack(
                null,
                FragmentManager.POP_BACK_STACK_INCLUSIVE
        );

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    private void switchThemeWithFade(int nightMode) {

        View rootView = findViewById(android.R.id.content);

        rootView.animate()
                .alpha(0f)
                .setDuration(200)
                .withEndAction(() -> {

                    AppCompatDelegate.setDefaultNightMode(nightMode);
                    recreate();

                    overridePendingTransition(
                            android.R.anim.fade_in,
                            android.R.anim.fade_out
                    );
                })
                .start();
    }
}
