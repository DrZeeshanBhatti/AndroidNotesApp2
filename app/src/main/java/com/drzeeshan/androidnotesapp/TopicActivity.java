package com.drzeeshan.androidnotesapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.github.barteksc.pdfviewer.PDFView;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.appcompat.widget.Toolbar;

public class TopicActivity extends AppCompatActivity {

    PDFView pdfView;
    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_topic);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ADD Toolbar with Setting 3 Dot Menue Item
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        findViewById(R.id.btnBackAbout).setOnClickListener(v -> finish());




        // Code for Bottom Navigation
        //EachButton Will Load a NEw Activity
        bottomNavigationView = findViewById(R.id.bottomNavigation);
        // ✅ Set selected item
        bottomNavigationView.setSelectedItemId(R.id.nav_chapters);
        //Event Handling the Bottom Navigation Buttons.
        bottomNavigationView.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(TopicActivity.this, MainActivity.class));
                return true;

            } else if (id == R.id.nav_search) {
                startActivity(new Intent(TopicActivity.this, SearchActivity.class));
                return true;

            } else if (id == R.id.nav_chapters) {
                startActivity(new Intent(TopicActivity.this, AllChaptersActivity.class));
                return true;

            } else if (id == R.id.nav_about) {
                startActivity(new Intent(TopicActivity.this, AboutActivity.class));
                return true;
            }

            return false;
        }); //End of Botton Navigation onClick Button Event Code


        Bundle extra = getIntent().getExtras();

        String chapterKey = "0";

        if(extra != null){
            chapterKey = extra.getString("Topic");
            Log.d("ZeeshanLog", "Chapter Key is " + chapterKey);
        }

        TextView txtTopicTitle = findViewById(R.id.txtChp_1);

        pdfView = findViewById(R.id.pdfView);

        // Lets Load the Title and PDF file Dynamically .
        // this is simple yet professional approach
        // Now there is no need to use 50 If-Else statemetns for each chapter.
        //How This Works
           // Example:
                //chapterKey = "Chapter-5: Material Design"

            //Step-by-step:
                // split(":")[0] → "Chapter-5"
                // replace("Chapter-", "") → "5"
                // pdfFileName → "chapter-5.pdf"

            //Automatically loads:
                // chapter-5.pdf
        //Advantages
            //No if-else needed
            //Works for 50 chapters
            // Works for 100 chapters
            // Clean code
            // Professional approach
            // Easy maintenance

        //1. Lets extract the chapter number automatically and load PDF dynamically.
        // Set Title
        txtTopicTitle.setText(chapterKey);

        //2. Extract Chapter Number from the array key
        //since the filename is "Chapter-1: Title" , We will seperate chapter numebr from this
        String chapterNumber = chapterKey.split(":")[0].replace("Chapter-", "").trim();
        Log.d("ZeeshanLog", "Chapter Number is " + chapterNumber);

        // 3.Create PDF File Name
        //since all chapter filename have format chapter-1, chapter-2,
        //we will create the filename dynamicayly,
        String pdfFileName = "chapter-" + chapterNumber + ".pdf";
        Log.d("ZeeshanLog", "pdf filename is " + pdfFileName);

        //4. Load PDF
        try {
        pdfView.fromAsset(""+pdfFileName)
                .enableSwipe(true)
                .swipeHorizontal(false)
                .enableDoubletap(true)
                .onError(t -> {
                    t.printStackTrace();
                    Log.d("ZeeshanLog", "pdf not found: " + pdfFileName);
                })
                .load();
        } catch (Exception e) {
            Toast.makeText(TopicActivity.this, "PDF not found", Toast.LENGTH_SHORT).show();
        }

        /*
        if(chapterKey.equals("Chapter-1: Getting Started with Android")){
            //SEt Chapter Title
            txtTopicTitle.setText(chapterKey);

            //You can load an dimage if you have ImageView instead of TextView
            //imageTitle.setImageResource(R.drawable.image_a);

            //OR
            //You can load a Webpage if you have WebView compont insteat of TExt View Content
            //myPage.loadURL(path); // WebVew myPage object

            //Load PDF from the Asset Folder
            pdfView.fromAsset("chapter-1.pdf")
                    .enableSwipe(true)
                    .swipeHorizontal(false)
                    .enableDoubletap(true)
                    .load();
        }
        else  if(chapterKey.equals("Chapter-2: Android Studio")){
            txtTopicTitle.setText(chapterKey);

            //You can load an dimage if you have ImageView instead of TextView
            //imageTitle.setImageResource(R.drawable.image_a);

            //OR
            //You can load a Webpage if you have WebView compont insteat of TExt View Content
            //myPage.loadURL(path); // WebVew myPage object

            //Load PDF from the Asset Folder
            pdfView.fromAsset("chapter-2.pdf")
                    .enableSwipe(true)
                    .swipeHorizontal(false)
                    .enableDoubletap(true)
                    .load();
        }
        else  if(chapterKey.equals("Chapter-3: Instant Run in Android Studio")){
            txtTopicTitle.setText(chapterKey);

            //Load PDF from the Asset Folder
            pdfView.fromAsset("chapter-3.pdf")
                    .enableSwipe(true)
                    .swipeHorizontal(false)
                    .enableDoubletap(true)
                    .load();
        }

        */

    }@Override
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