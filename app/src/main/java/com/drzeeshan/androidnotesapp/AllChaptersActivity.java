package com.drzeeshan.androidnotesapp;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class AllChaptersActivity extends AppCompatActivity {
    BottomNavigationView bottomNavigationView;

    String[] topics;
    String currentTopic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_all_chapters);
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
        bottomNavigationView.setSelectedItemId(R.id.nav_chapters);
        //Event Handling the Bottom Navigation Buttons.
        bottomNavigationView.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(AllChaptersActivity.this, MainActivity.class));
                return true;

            } else if (id == R.id.nav_search) {
                startActivity(new Intent(AllChaptersActivity.this, SearchActivity.class));
                return true;

            } else if (id == R.id.nav_chapters) {
                //startActivity(new Intent(AllChaptersActivity.this, AllChaptersActivity.class));
                return true;

            } else if (id == R.id.nav_about) {
                startActivity(new Intent(AllChaptersActivity.this, AboutActivity.class));
                return true;
            }

            return false;
        }); //End of Botton Navigation onClick Button Event Code

        // Load All Chapters
        LinearLayout container = findViewById(R.id.topicContainer);
        TextView txtTitle = findViewById(R.id.txtChapterTitle);

        // to read all the topic names
        topics =  ChapterData.section0;


            //Show List of Chapters
            //create a dynamic list of chapters and show in new text field.
            topics = ChapterData.section_all;


        // Loop through the Topics list and create text view UI
        for(int i=0; i < topics.length; i++){

            final String currentTopic = topics[i];   // FIX HERE

            Log.d("ZeeshanLog", "Current topic is " + currentTopic);

            CardView card = new CardView(this);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT);

            params.setMargins(10,30,10,20);

            card.setLayoutParams(params);
            card.setRadius(16);
            card.setCardElevation(8);

            TextView txt = new TextView(this);

            txt.setText(currentTopic);
            txt.setTextSize(20);
            txt.setPadding(20,30,20,20);
            txt.setTypeface(null, Typeface.BOLD);
            txt.setMaxHeight(250);

            card.addView(txt);

            txt.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    Intent intent = new Intent(AllChaptersActivity.this, TopicActivity.class);
                    intent.putExtra("Topic", currentTopic);
                    startActivity(intent);

                    Toast.makeText(AllChaptersActivity.this, currentTopic +" Selected", Toast.LENGTH_SHORT).show();
                }
            });

            container.addView(card);
        }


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