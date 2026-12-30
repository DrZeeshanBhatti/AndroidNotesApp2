package com.drzeeshan.androidnotesapp;


import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.FrameLayout;

import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;

import com.google.android.gms.ads.LoadAdError;


import org.jetbrains.annotations.NotNull;


public class AdManager {

    private AdView adView;

    @SuppressWarnings("deprecation")
    public void loadBannerAd(Activity activity, View view, int containerId) {

        // Initialize Ads
        MobileAds.initialize(activity, initializationStatus -> {
            
            // Find Container
            FrameLayout adContainerView = view.findViewById(containerId);
            if (adContainerView == null) return;

            // Create AdView
            adView = new AdView(activity);
            
            // Use Test Ad Unit ID to ensure ads load during development without Error 0 or 3
            //adView.setAdUnitId("ca-app-pub-3940256099942544/6300978111");
            // TODO: Uncomment your actual ad unit ID before publishing to the Play Store
             adView.setAdUnitId("ca-app-pub-3940256099942544/6300978111");

            // Calculate correct adaptive banner width dynamically
            int widthPixels;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
                android.view.WindowMetrics windowMetrics = activity.getWindowManager().getCurrentWindowMetrics();
                widthPixels = windowMetrics.getBounds().width();
            } else {
                DisplayMetrics outMetrics = new DisplayMetrics();
                activity.getWindowManager().getDefaultDisplay().getMetrics(outMetrics);
                widthPixels = outMetrics.widthPixels;
            }
            float density = activity.getResources().getDisplayMetrics().density;
            int adWidth = (int) (widthPixels / density);

            // Adaptive Banner
            adView.setAdSize(
                    AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(
                            activity, adWidth
                    )
            );

            // Add to container
            adContainerView.removeAllViews();
            adContainerView.addView(adView);

            // Load Ad
            AdRequest adRequest = new AdRequest.Builder().build();
            adView.loadAd(adRequest);

            // Listener
            adView.setAdListener(new AdListener() {
                @Override
                public void onAdLoaded() {
                    super.onAdLoaded();
                }

                @Override
                public void onAdFailedToLoad(@NotNull LoadAdError loadAdError) {
                    super.onAdFailedToLoad(loadAdError);
                    android.util.Log.e("AdManager", "Ad failed to load: " + loadAdError.getCode() + " - " + loadAdError.getMessage());
                }
            });
            
        });
    }

    public void destroyAd() {
        if (adView != null) {
            adView.destroy();
        }
    }
}
