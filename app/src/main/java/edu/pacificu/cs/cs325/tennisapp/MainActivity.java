package edu.pacificu.cs.cs325.tennisapp;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.pacificu.cs.cs325.tennisapp.databinding.ActivityMainBinding;

/**
 * This is the main activity that runs our fragment views. navigation, and database implementation
 *
 * @author ALL
 */

public class MainActivity extends AppCompatActivity
{
  private TennisDBDAO dataDAO;
  private TextView tvFirst;
  private ActivityMainBinding mcBinding;
  public Match theMatch;
  public MatchFormat theFormat;
  public Player playerOne;
  public Player playerTwo;
  public Player currentPlayer;
  public Bitmap bmOverlay;
  private ActivityResultLauncher<Intent> mActivityLauncher;

  /**
   * This is our onCreate which handles all our functionality in our main activity including the
   * items mentioned above
   * @param savedInstanceState If the activity is being re-initialized after
   *     previously being shut down then this Bundle contains the data it most
   *     recently supplied in {@link #onSaveInstanceState}.  <b><i>Note: Otherwise it is null.</i></b>
   *
   */
  @Override
  protected void onCreate (Bundle savedInstanceState)
  {
    super.onCreate (savedInstanceState);
    EdgeToEdge.enable (this);
    //ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.tvPointsWonFirst), (v, insets) -> {
    //   Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
    //   v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
    //   return insets;
    //});

    theMatch = new Match ();
    theFormat = new MatchFormat ();
    playerOne = new Player ();
    playerTwo = new Player ();
    currentPlayer = null;
    bmOverlay = null;

    ExecutorService cExec = Executors.newSingleThreadExecutor ();
    cExec.execute (() -> {
      //database stuff
    });

    mcBinding = ActivityMainBinding.inflate (getLayoutInflater ());
    View view = mcBinding.getRoot ();
    setContentView (view);

    replaceFragment (new MatchSetupFragment ());

    mActivityLauncher = registerForActivityResult (
        new ActivityResultContracts.StartActivityForResult (),
        new ActivityResultCallback<ActivityResult> ()
        {

          /**
           * The function returns the result from the data transfer activity through and Extra
           * @param result the result returned from the activity
           */
          @Override
          public void onActivityResult (ActivityResult result)
          {
            Log.d ("Activity", "In Result");
            if (result.getResultCode () == Activity.RESULT_OK)
            {
              Intent intent = result.getData ();
              if (null != intent)
              {
                String cText = intent.getStringExtra (Intent.EXTRA_TEXT);
                mcBinding.tvInputTemperature.setText (cText);
              }
            }
          }
        });

    mcBinding.bottomNavigationView.setOnItemSelectedListener (item -> {

      Log.d ("bottomNav", "Item selected: " + item.getItemId ());

      if (item.getTitle ().equals ("Match Setup"))
      {
        replaceFragment (new MatchSetupFragment ());
      }

      else if (item.getTitle ().equals ("Scoring System"))
      {
        replaceFragment (new ScoringSystemFragment ());
      }

      else if (item.getTitle ().equals ("Analytical Breakdown"))
      {

        replaceFragment (new AnalyiticalBreakdownFragment ());
      }

      else if (item.getTitle ().equals ("Search Player"))
      {
        replaceFragment (new PlayerSearchFragment ());
      }

      else
      {
        Intent resultIntent = new Intent
            (this, DataTransfer.class);
        mActivityLauncher.launch (resultIntent);
      }

      return true;
    });
  }

  /**
   * This is a functioned used to replace all of our fragments when an option is clicked on the
   * navigation bar.
   * @param fragment the fragment that the user specifies from the navigation bar
   */
  private void replaceFragment (Fragment fragment)
  {
    FragmentManager fragmentManger = getSupportFragmentManager ();
    FragmentTransaction fragmentTransaction = fragmentManger.beginTransaction ();
    fragmentTransaction.replace (R.id.fragment_container_view, fragment);
    fragmentTransaction.commit ();
  }
}