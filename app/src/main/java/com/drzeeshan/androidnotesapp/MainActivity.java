package com.drzeeshan.androidnotesapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    private AdManager adManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        adManager = new AdManager();
        adManager.loadBannerAd(this, findViewById(android.R.id.content), R.id.ad_view_container);


        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Code for Bottom Navigation
        //EachButton Will Load a NEw Activity
        bottomNavigationView = findViewById(R.id.bottomNavigation);

        // ✅ Set selected item
        bottomNavigationView.setSelectedItemId(R.id.nav_home);
        //Event Handling the Bottom Navigation Buttons.
        bottomNavigationView.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                //startActivity(new Intent(MainActivity.this, MainActivity.class));
                return true;

            } else if (id == R.id.nav_search) {
                startActivity(new Intent(MainActivity.this, SearchActivity.class));
                return true;

            } else if (id == R.id.nav_chapters) {
                startActivity(new Intent(MainActivity.this, AllChaptersActivity.class));
                return true;

            } else if (id == R.id.nav_about) {
                startActivity(new Intent(MainActivity.this, AboutActivity.class));
                return true;
            }

            return false;
        }); //End of Botton Navigation onClick Button Event Code



        TextView txtChp1 = findViewById(R.id.txtChp_1);
        TextView txtChp2 = findViewById(R.id.txtChp_2);
        TextView txtChp3 = findViewById(R.id.txtChp_3);
        TextView txtChp4 = findViewById(R.id.txtChp_4);
        TextView txtChp5 = findViewById(R.id.txtChp_5);
        TextView txtChp6 = findViewById(R.id.txtChp_6);
        TextView txtChp7 = findViewById(R.id.txtChp_7);
        TextView txtChp8 = findViewById(R.id.txtChp_8);
        TextView txtChp9 = findViewById(R.id.txtChp_9);
        TextView txtChp10 = findViewById(R.id.txtChp_10);


        //Button Event for Chapter 1
        txtChp1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent myChange = new Intent(MainActivity.this, MainChapter.class);
                myChange.putExtra("Chapter", "1");
                //myChange.putExtra(“htmlFile”, “file:///android.asset/myWebPage.html”);
                startActivity(myChange);
            }
        });

        //Button Event for Chapter 2
        txtChp2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myChange = new Intent(MainActivity.this, MainChapter.class);
                myChange.putExtra("Chapter", "2");
               // myChange.putExtra("Book", "MyBook");
               // myChange.putExtra("Website", "W3Schools");
                //myChange.putExtra(“htmlFile”, “file:///android.asset/myWebPage.html”);
                startActivity(myChange);
            }
        });

        //Button Event for Chapter 3
        txtChp3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myChange = new Intent(MainActivity.this, MainChapter.class);
                myChange.putExtra("Chapter", "3");
                //myChange.putExtra(“htmlFile”, “file:///android.asset/myWebPage.html”);
                startActivity(myChange);
            }
        });

        //Button Event for Chapter 4
        txtChp4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myChange = new Intent(MainActivity.this, MainChapter.class);
                myChange.putExtra("Chapter", "4");
                startActivity(myChange);
            }
        });

        //Button Event for Chapter 5
        txtChp5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myChange = new Intent(MainActivity.this, MainChapter.class);
                myChange.putExtra("Chapter", "5");
                startActivity(myChange);
            }
        });

        //Button Event for Chapter 6
        txtChp6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myChange = new Intent(MainActivity.this, MainChapter.class);
                myChange.putExtra("Chapter", "6");
                startActivity(myChange);
            }
        });

        //Button Event for Chapter 7
        txtChp7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myChange = new Intent(MainActivity.this, MainChapter.class);
                myChange.putExtra("Chapter", "7");
                startActivity(myChange);
            }
        });

        //Button Event for Chapter 8
        txtChp8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myChange = new Intent(MainActivity.this, MainChapter.class);
                myChange.putExtra("Chapter", "8");
                startActivity(myChange);
            }
        });

        //Button Event for Chapter 9
        txtChp9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myChange = new Intent(MainActivity.this, MainChapter.class);
                myChange.putExtra("Chapter", "9");
                startActivity(myChange);
            }
        });

        //Button Event for Chapter 10
        txtChp10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myChange = new Intent(MainActivity.this, MainChapter.class);
                myChange.putExtra("Chapter", "10");
                startActivity(myChange);
            }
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
        //adManager.destroyAd();
    }

}