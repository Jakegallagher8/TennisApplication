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
    public Match theMatch;
    public MatchFormat theFormat;
    public Player playerOne;
    public Player playerTwo;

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

        theMatch = new Match ();
        theFormat = new MatchFormat ();
        playerOne = new Player ();
        playerTwo = new Player ();

        ExecutorService cExec = Executors.newSingleThreadExecutor ();
        cExec.execute (() -> {
            //database stuff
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