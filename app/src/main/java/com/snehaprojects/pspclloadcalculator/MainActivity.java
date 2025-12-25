package com.snehaprojects.pspclloadcalculator;

import android.app.Activity;
import android.os.Bundle;

import com.google.android.gms.ads.AdError;
import com.google.android.material.snackbar.Snackbar;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.snehaprojects.pspclloadcalculator.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;





public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;
    //Interstitial Ad code
    private InterstitialAd mInterstitialAd;
    private static final String TAG = "MainActivity";




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
      binding = ActivityMainBinding.inflate(getLayoutInflater());
        //ActivityMainBinding: This is a generated class that represents your layout file activity_main.xml. It's created automatically when you enable View Binding in your project.
//inflate(): This method is called on the ActivityMainBinding class to create an instance of the binding object. It takes a LayoutInflater as an argument, which is used to inflate the layout file.
//getLayoutInflater(): This method returns the LayoutInflater associated with your Activity.
//binding = ...: The result of the inflate() call (the binding object) is assigned to the binding variable.


        setContentView(binding.getRoot());

    //binding.getRoot(): This retrieves the root view of your layout hierarchy from the binding object.
        //setContentView(): This method is called to set the content view of your Activity to the root view obtained from the binding object. This essentially displays your layout on the screen.

        setSupportActionBar(binding.toolbar);
    // tells your Activity to use the Toolbar you defined in your layout as the ActionBar. The ActionBar is the top bar in your Activity that typically displays the app title, navigation controls, and other action items

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        //This line obtains a NavController instance associated with your navigation host Fragment.
        appBarConfiguration = new AppBarConfiguration.Builder(navController.getGraph()).build();
        //This line creates an AppBarConfiguration object that configures the behavior of the ActionBar.
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        //This line configures the ActionBar with the NavController and AppBarConfiguration.

        binding.fab.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view) {
                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAnchorView(R.id.fab)
                        .setAction("Action", null).show();
            }
        }
        //This part of the code sets an OnClickListener for your FAB.
                //When the FAB is clicked, it displays a Snackbar message.
                //Snackbar.make() creates the Snackbar.
                //setAnchorView(R.id.fab) positions the Snackbar relative to the FAB.
                //setAction("Action", null) adds an action button to the Snackbar (currently with no functionality).
                //show() displays the Snackbar.
        );
        //to initialised Ads
        MobileAds.initialize(this, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(@NonNull InitializationStatus initializationStatus) {
            }



        });

        InterstitialAdHelper interstitialAdHelper = new InterstitialAdHelper(this);







    }



    public class InterstitialAdHelper {
        private static final String TAG = "InterstitialAdHelper";
        private static final int AD_INTERVAL_MILLIS = 3*60* 1000; // 3 minutes
        private InterstitialAd interstitialAd;
        private final Handler handler = new Handler(Looper.getMainLooper());

        public InterstitialAdHelper(Context context) {
            loadAd(context); // Load the first ad immediately
            handler.postDelayed(() -> loadAd(context), AD_INTERVAL_MILLIS); // Schedule for repeated loading
        }

        private void loadAd(Context context) {
            AdRequest adRequest = new AdRequest.Builder().build();
            InterstitialAd.load(context, "ca-app-pub-3940256099942544/1033173712", adRequest,
                    new InterstitialAdLoadCallback() {
                        @Override
                        public void onAdLoaded(@NonNull InterstitialAd ad) {
                            interstitialAd = ad;
                            Log.d(TAG, "Ad loaded");
                            showAdIfReady(context);
                        }

                        @Override
                        public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                            Log.d(TAG, "Ad failed to load: " + loadAdError.getMessage());
                            interstitialAd = null;
                        }
                    });
        }

        private void showAdIfReady(Context context) {
            if (interstitialAd != null) {
                interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                    @Override
                    public void onAdDismissedFullScreenContent() {
                        Log.d(TAG, "Ad dismissed fullscreen content.");
                        interstitialAd = null;

                    }
                });
                interstitialAd.show((Activity) context);
            } else {
                Log.d(TAG, "Ad wasn't loaded yet.");
            }
        }

        public void stopAdLoading() {
            handler.removeCallbacksAndMessages(null); // Stop all scheduled tasks
        }
    }


    //next codes





    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
    //lifecycle method in Android Activities. It's called when the system is first creating the options menu for your Activity. The options menu is typically displayed as an overflow menu (three vertical dots) in the ActionBar or Toolbar.

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

         //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }




}