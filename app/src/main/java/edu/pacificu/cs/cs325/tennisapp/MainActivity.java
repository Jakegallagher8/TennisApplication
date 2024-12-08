package edu.pacificu.cs.cs325.tennisapp;

import android.app.Activity;
import android.content.Intent;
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

public class MainActivity extends AppCompatActivity {
    private TennisDBDAO dataDAO;
    private TextView tvFirst;
    private ActivityMainBinding mcBinding;
    public Match theMatch;
    public MatchFormat theFormat;
    public Player playerOne;
    public Player playerTwo;
    private ActivityResultLauncher<Intent> mActivityLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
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

        replaceFragment(new MatchSetupFragment());

        mActivityLauncher = registerForActivityResult (
                new ActivityResultContracts.StartActivityForResult (),
                new ActivityResultCallback<ActivityResult>()
                {
                    @Override
                    public void onActivityResult (ActivityResult result)
                    {
                        Log.d("Activity", "In Result");
                        if (result.getResultCode () == Activity.RESULT_OK) {
                            Intent intent = result.getData ();
                            if (null != intent) {
                                String cText =
                                        intent.getStringExtra(Intent.EXTRA_TEXT);

                            }
                        }
                    }
                });


        mcBinding.bottomNavigationView.setOnItemSelectedListener(item -> {

            Log.d("bottomNav", "Item selected: " + item.getItemId());

            switch(item.getItemId()){

                case 2131231024:
                    replaceFragment(new MatchSetupFragment());
                    break;
                case 2131231154:
                    replaceFragment(new ScoringSystemFragment());
                    break;
                case 2131230799:
                    replaceFragment(new AnalyiticalBreakdownFragment());
                    break;
                case 2131231133:
                    replaceFragment(new PlayerSearchFragment());
                    break;
                case 2131230890:
                    Intent resultIntent = new Intent (this, DataTransfer.class);
                        mActivityLauncher.launch (resultIntent);
                    break;
            }
            return true;
        });
    }

    private void replaceFragment(Fragment fragment){
        FragmentManager fragmentManger = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManger.beginTransaction();
        fragmentTransaction.replace(R.id.fragment_container_view, fragment);
        fragmentTransaction.commit();
    }
}