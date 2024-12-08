package edu.pacificu.cs.cs325.tennisapp;

import android.app.SearchManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.net.URL;

import edu.pacificu.cs.cs325.tennisapp.databinding.ActivityDataTransferBinding;
import edu.pacificu.cs.cs325.tennisapp.databinding.ActivityMainBinding;

public class DataTransfer extends AppCompatActivity {

    private ActivityDataTransferBinding mcBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_data_transfer);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mcBinding = ActivityDataTransferBinding.inflate(getLayoutInflater());
        View view = mcBinding.getRoot();
        setContentView(view);

        mcBinding.btnSend.setOnClickListener((v ->{
            Intent browserIntent = new Intent(Intent.ACTION_WEB_SEARCH);
            browserIntent.putExtra(SearchManager.QUERY, mcBinding.editGoogleText.getText().toString());
            startActivity(browserIntent);
        }));
    }
}