package com.drzeeshan.androidnotesapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.appcompat.widget.Toolbar;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class SearchActivity extends AppCompatActivity {
    BottomNavigationView bottomNavigationView;

    EditText edtSearch;
    ListView listView;
    ArrayAdapter<String> adapter;

    String[] allChapters = ChapterData.section_all;

    private AdManager adManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        adManager = new AdManager();
        adManager.loadBannerAd(this, findViewById(android.R.id.content), R.id.ad_view_container);

        // ADD Toolbar with Setting 3 Dot Menue Item
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Code for Bottom Navigation
        //EachButton Will Load a NEw Activity
        bottomNavigationView = findViewById(R.id.bottomNavigation);

        // ✅ Set selected item
        bottomNavigationView.setSelectedItemId(R.id.nav_search);

        //Event Handling the Bottom Navigation Buttons.
        bottomNavigationView.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(SearchActivity.this, MainActivity.class));
                return true;

            } else if (id == R.id.nav_search) {
                //startActivity(new Intent(SearchActivity.this, SearchActivity.class));
                return true;

            } else if (id == R.id.nav_chapters) {
                startActivity(new Intent(SearchActivity.this, AllChaptersActivity.class));
                return true;

            } else if (id == R.id.nav_about) {
                startActivity(new Intent(SearchActivity.this, AboutActivity.class));
                return true;
            }

            return false;
        }); //End of Botton Navigation onClick Button Event Code

        //*******************
        // Search Logic

        edtSearch = findViewById(R.id.edtSearch);
        listView = findViewById(R.id.listViewChapters);

        // Adapter
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                allChapters
        );

        listView.setAdapter(adapter);

        // 🔍 Live Search (IMPORTANT PART)
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.getFilter().filter(s);   // 🔥 Auto filtering
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // 📌 Click on Item
        listView.setOnItemClickListener((parent, view, position, id) -> {

            String selectedChapter = adapter.getItem(position);

            Intent intent = new Intent(SearchActivity.this, TopicActivity.class);
            intent.putExtra("Topic", selectedChapter);
            startActivity(intent);
        });

        //Search Button Logic
        Button btnSearch = findViewById(R.id.btnSearch);

        btnSearch.setOnClickListener(v -> {
            String query = edtSearch.getText().toString();
            adapter.getFilter().filter(query);
        });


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

    @Override
    protected void onDestroy() {
        super.onDestroy();
        adManager.destroyAd();
    }
}