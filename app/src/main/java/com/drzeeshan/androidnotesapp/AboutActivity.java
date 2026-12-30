package com.drzeeshan.androidnotesapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class AboutActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_about);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ADD Toolbar with Setting 3 Dot Menue Item
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Code for Bottom Navigation
        //EachButton Will Load a NEw Activity
        bottomNavigationView = findViewById(R.id.bottomNavigation);
        // ✅ Set selected item
        bottomNavigationView.setSelectedItemId(R.id.nav_about);


        //Event Handling the Bottom Navigation Buttons.
        bottomNavigationView.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(AboutActivity.this, MainActivity.class));
                return true;

            } else if (id == R.id.nav_search) {
                startActivity(new Intent(AboutActivity.this, SearchActivity.class));
                return true;

            } else if (id == R.id.nav_chapters) {
                startActivity(new Intent(AboutActivity.this, AllChaptersActivity.class));
                return true;

            } else if (id == R.id.nav_about) {
                //startActivity(new Intent(AboutActivity.this, AboutActivity.class));
                return true;
            }

            return false;
        }); //End of Botton Navigation onClick Button Event Code


        findViewById(R.id.btnBackAbout).setOnClickListener(v -> finish());

        findViewById(R.id.rowWebsite).setOnClickListener(v -> openUrl("https://codewithdrzeeshanbhatti.com/"));
        findViewById(R.id.rowPlayStore).setOnClickListener(v -> openUrl("https://play.google.com/store/apps/developer?id=Dr.+Zeeshan+Bhatti"));
        findViewById(R.id.rowYouTube).setOnClickListener(v -> openUrl("https://www.youtube.com/@CodeWithZeeshanBhatti"));

        findViewById(R.id.btnContact).setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(android.content.Intent.ACTION_SENDTO);
            intent.setData(android.net.Uri.parse("mailto:zeeshan.bhatti@usindh.edu.pk"));
            intent.putExtra(android.content.Intent.EXTRA_SUBJECT, "Query regarding Age Calculator App");
            try {
                startActivity(android.content.Intent.createChooser(intent, "Send Email"));
            } catch (android.content.ActivityNotFoundException ex) {
                // No email app installed
            }
        });
    }

    private void openUrl(String url) {
        android.content.Intent intent = new android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(url));
        startActivity(intent);
    }



    @Override
    protected void onDestroy() {
        super.onDestroy();

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.top_menu, menu);
        return true;
    }

    //Handle clicks
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_home) {
            startActivity(new Intent(this, MainActivity.class));

        } else if (id == R.id.menu_search) {
            startActivity(new Intent(this, SearchActivity.class));

        } else if (id == R.id.menu_profile) {
            startActivity(new Intent(this, AllChaptersActivity.class));

        } else if (id == R.id.menu_settings) {
            startActivity(new Intent(this, AboutActivity.class));
        }

        return true;
    }
}