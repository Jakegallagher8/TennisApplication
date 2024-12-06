package edu.pacificu.cs.cs325.tennisapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.pacificu.cs.cs325.tennisapp.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private TennisDBDAO dataDAO;
    private TextView tvFirst;
    private ActivityMainBinding mcBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.tvPointsWonFirst), (v, insets) -> {
         //   Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
         //   v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
         //   return insets;
        //});

        ExecutorService cExec = Executors.newSingleThreadExecutor ();
        cExec.execute (() -> {
            MatchFormat theFormat = new MatchFormat ("Casual", 3,false, 5, 5, false);
            Player playerGuy = new Player ("theGuy");
            Player playerGal = new Player ("theGal");
            Match theMatch = new Match (playerGuy, playerGal, theFormat);
            Point thePoint = new Point (1, 4, 4, 1000, false,false);
            theMatch.setmMatchWinner (playerGuy);
            theMatch.setmPOneFinalScore (2);
            theMatch.setmPTwoFinalScore (1);
            Game theGame = new Game (1, playerGuy, 1, 1);
            dataDAO = new TennisDBDAO ();
            dataDAO.openDB ();
            String name = dataDAO.getPlayerName (1);
            //int playerGuyID = dataDAO.insertPlayer(playerGuy);
            //int playerGalID = dataDAO.insertPlayer(playerGal);
            //int formatID = dataDAO.insertFormat (theFormat);
            //int matchID = dataDAO.insertMatch (theMatch);
            //dataDAO.insertPoint (thePoint, playerGuy, 1);
            ArrayList<Integer> playermatch = new ArrayList<> ();
            playermatch = dataDAO.getPlayerMatches ("Player Two", 10);
            dataDAO.closeDB ();
            runOnUiThread (() -> {
            });
        });

        mcBinding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = mcBinding.getRoot();
        setContentView(view);

        getSupportFragmentManager ().beginTransaction ()
                .setReorderingAllowed (true)
                .add (R.id.fragment_container_view,
                        MatchSetupFragment.class, null)
                .commit ();

        mcBinding.btnMatchSetup.setOnClickListener((v) -> {
            getSupportFragmentManager ().beginTransaction ()
                    .setReorderingAllowed (true)
                    .add (R.id.fragment_container_view,
                            MatchSetupFragment.class, null)
                    .commit ();
        });


        mcBinding.btnAnalyticalBreakdown.setOnClickListener((v)->{
            getSupportFragmentManager ().beginTransaction ()
                    .setReorderingAllowed (true)
                    .replace (R.id.fragment_container_view, AnalyiticalBreakdownFragment.class,
                            null)
                    .commit ();
        });

        mcBinding.btnPlayerSearch.setOnClickListener((v)->{
            getSupportFragmentManager ().beginTransaction ()
                    .setReorderingAllowed (true)
                    .replace (R.id.fragment_container_view, PlayerSearchFragment.class,
                            null)
                    .commit ();
        });

        mcBinding.btnScoringSystem.setOnClickListener((v)->{
            getSupportFragmentManager ().beginTransaction ()
                    .setReorderingAllowed (true)
                    .replace (R.id.fragment_container_view, ScoringSystemFragment.class,
                            null)
                    .commit ();
        });

        mcBinding.btnDataTransfer.setOnClickListener((v) ->{
            getSupportFragmentManager ().beginTransaction ()
                    .setReorderingAllowed (true)
                    .replace (R.id.fragment_container_view, DataTransferFragment.class,
                            null)
                    .commit ();
        });

    }
}