package edu.pacificu.cs.cs325.tennisapp;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import edu.pacificu.cs.cs325.tennisapp.databinding.ActivityScoringSystemBinding;

public class ScoringSystem extends AppCompatActivity
{
  private ActivityScoringSystemBinding mcBinding;

  @Override
  protected void onCreate (Bundle savedInstanceState)
  {
    super.onCreate (savedInstanceState);
    EdgeToEdge.enable (this);

    mcBinding = ActivityScoringSystemBinding.inflate(getLayoutInflater());
    View view = mcBinding.getRoot();
    setContentView(view);

    ViewCompat.setOnApplyWindowInsetsListener (findViewById (R.id.main), (v, insets) -> {
      Insets systemBars = insets.getInsets (WindowInsetsCompat.Type.systemBars ());
      v.setPadding (systemBars.left, systemBars.top, systemBars.right,
          systemBars.bottom);
      return insets;
        });
  }
}