package edu.pacificu.cs.cs325.tennisapp;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    private TennisDBDAO dataDAO;
    private TextView tvFirst;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.tvPointsWonFirst), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvFirst = findViewById (R.id.tvFirst);

        ExecutorService cExec = Executors.newSingleThreadExecutor ();
        cExec.execute (() -> {
            Player playerGuy = new Player ("theGuy");
            Game theGame = new Game (1, playerGuy, 1, 1);
            dataDAO = new TennisDBDAO ();
            dataDAO.openDB ();
            String name = dataDAO.getPlayerName (1);
            dataDAO.insertGame (theGame, 1);
            dataDAO.closeDB ();
            runOnUiThread (() -> {
                tvFirst.setText (name);
            });
        });

    }
}