package edu.pacificu.cs.cs325.tennisapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import edu.pacificu.cs.cs325.tennisapp.databinding.FragmentDataTransferBinding;

public class DataTransferFragment extends Fragment
{
  private FragmentDataTransferBinding mcBinding;

  public DataTransferFragment ()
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
    mcBinding = edu.pacificu.cs.cs325.tennisapp.databinding.FragmentDataTransferBinding.inflate(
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
    super.onViewCreated (view, savedInstanceState);

    mcBinding.btnImportURL.setOnClickListener ((v) -> {

    });
  }
}