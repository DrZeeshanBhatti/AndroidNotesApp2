package com.drzeeshan.androidnotesapp;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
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

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import org.jspecify.annotations.NonNull;

public class MainChapter extends AppCompatActivity {

    String[] topics;
    String currentTopic;

    BottomNavigationView bottomNavigationView;

    private AdManager adManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_chapter);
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
        bottomNavigationView.setSelectedItemId(R.id.nav_chapters);
        //Event Handling the Bottom Navigation Buttons.
        bottomNavigationView.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(MainChapter.this, MainActivity.class));
                return true;

            } else if (id == R.id.nav_search) {
                startActivity(new Intent(MainChapter.this, SearchActivity.class));
                return true;

            } else if (id == R.id.nav_chapters) {
               // startActivity(new Intent(MainChapter.this, AllChaptersActivity.class));
                return true;

            } else if (id == R.id.nav_about) {
                startActivity(new Intent(MainChapter.this, AboutActivity.class));
                return true;
            }

            return false;
        }); //End of Botton Navigation onClick Button Event Code


        LinearLayout container = findViewById(R.id.topicContainer);
        TextView txtTitle = findViewById(R.id.txtChapterTitle);

        Bundle extra = getIntent().getExtras();
        String chapterKey = "0";

        // to read all the topic names
        topics =  ChapterData.section0;

        //Check if bundle extra object is null or not
        if(extra != null){
            //read the Chapter number from the estra bundle object
            chapterKey = extra.getString("Chapter");
        }

        if(chapterKey.equals("1")) {
            //Show List of Chapters
            //create a dynamic list of chapters and show in new text field.
            topics = ChapterData.section_1;

            //Access the Section Name from Strings.xml file
            txtTitle.setText(getString(R.string.section_n1));
        }
        else if(chapterKey.equals("2")) {
            //Show List of Chapters
            //create a dynamic list of chapters and show in new text field.
            topics = ChapterData.section_2;
            //Access the Section Name from Strings.xml file
            txtTitle.setText(getString(R.string.section_n2));
        }
        else if(chapterKey.equals("3")) {
            //Show List of Chapters
            //create a dynamic list of chapters and show in new text field.
            topics = ChapterData.section_3;
            //Access the Section Name from Strings.xml file
            txtTitle.setText(getString(R.string.section_n3));
        }
        else if(chapterKey.equals("4")) {
            //Show List of Chapters
            //create a dynamic list of chapters and show in new text field.
            topics = ChapterData.section_4;
            //Access the Section Name from Strings.xml file
            txtTitle.setText(getString(R.string.section_n4));
        }
        else if(chapterKey.equals("5")) {
            //Show List of Chapters
            //create a dynamic list of chapters and show in new text field.
            topics = ChapterData.section_5;
            //Access the Section Name from Strings.xml file
            txtTitle.setText(getString(R.string.section_n5));
        }
        else if(chapterKey.equals("6")) {
            //Show List of Chapters
            //create a dynamic list of chapters and show in new text field.
            topics = ChapterData.section_6;
            //Access the Section Name from Strings.xml file
            txtTitle.setText(getString(R.string.section_n6));
        }
        else if(chapterKey.equals("7")) {
            //Show List of Chapters
            //create a dynamic list of chapters and show in new text field.
            topics = ChapterData.section_7;
            //Access the Section Name from Strings.xml file
            txtTitle.setText(getString(R.string.section_n7));
        }
        else if(chapterKey.equals("8")) {
            //Show List of Chapters
            //create a dynamic list of chapters and show in new text field.
            topics = ChapterData.section_8;
            //Access the Section Name from Strings.xml file
            txtTitle.setText(getString(R.string.section_n8));
        }
        else if(chapterKey.equals("9")) {
            //Show List of Chapters
            //create a dynamic list of chapters and show in new text field.
            topics = ChapterData.section_9;
            //Access the Section Name from Strings.xml file
            txtTitle.setText(getString(R.string.section_n9));
        }
        else if(chapterKey.equals("10")) {
            //Show List of Chapters
            //create a dynamic list of chapters and show in new text field.
            topics = ChapterData.section_10;
            //Access the Section Name from Strings.xml file
            txtTitle.setText(getString(R.string.section_n10));
        }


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

                    Intent intent = new Intent(MainChapter.this, TopicActivity.class);
                    intent.putExtra("Topic", currentTopic);
                    startActivity(intent);

                    Toast.makeText(MainChapter.this, currentTopic +" Selected", Toast.LENGTH_SHORT).show();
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

    @Override
    protected void onDestroy() {
        super.onDestroy();
        adManager.destroyAd();


    }
}