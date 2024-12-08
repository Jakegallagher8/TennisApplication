package edu.pacificu.cs.cs325.tennisapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import edu.pacificu.cs.cs325.tennisapp.databinding.FragmentScoringSystemBinding;

public class ScoringSystemFragment extends Fragment
{
  private FragmentScoringSystemBinding mcBinding;

  public ScoringSystemFragment ()
  {
    // Required empty public constructor
  }

  @Override
  public void onCreate (Bundle savedInstanceState)
  {
    super.onCreate (savedInstanceState);
  }

  @Override
  public View onCreateView (LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
  {
    mcBinding = edu.pacificu.cs.cs325.tennisapp.databinding.FragmentScoringSystemBinding.inflate(
        getLayoutInflater());
    View view = mcBinding.getRoot();
    return view;

  }

  @Override
  public void onDestroyView ()
  {
    super.onDestroyView ();
  }

  @Override
  public void onViewCreated (@NonNull View view,
      @Nullable Bundle savedInstanceState)
  {
    MainActivity main = (MainActivity)getActivity ();
    super.onViewCreated (view, savedInstanceState);

    mcBinding.btnFault.setOnClickListener ((v) -> {

    });

    mcBinding.btnAce.setOnClickListener ((v) -> {

    });

    mcBinding.btnP2Win.setOnClickListener ((v) -> {

    });

    mcBinding.btnP2Penalty.setOnClickListener ((v) -> {

    });

    mcBinding.btnP1Win.setOnClickListener ((v) -> {

    });

    mcBinding.btnP1ForcedE.setOnClickListener ((v) -> {

    });

    mcBinding.btnP2ForcedE.setOnClickListener ((v) -> {

    });

    mcBinding.btnSave.setOnClickListener ((v) -> {

    });

    mcBinding.btnP1UnforcedE.setOnClickListener ((v) -> {

    });

    mcBinding.btnP2UnforcedE.setOnClickListener ((v) -> {

    });

    mcBinding.btnP1Penalty.setOnClickListener ((v) -> {

    });

    mcBinding.btnP1ManScore.setOnClickListener ((v) -> {

    });

    mcBinding.btnP2ManScore.setOnClickListener ((v) -> {

    });
  }
}