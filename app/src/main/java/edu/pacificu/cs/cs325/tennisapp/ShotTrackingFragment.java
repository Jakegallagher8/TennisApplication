package edu.pacificu.cs.cs325.tennisapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import edu.pacificu.cs.cs325.tennisapp.databinding.FragmentShotTrackingBinding;

/**
 * The class used for our shot tracking fragment
 * @author Keolakupono Mataele
 */

public class ShotTrackingFragment extends Fragment
{
  private FragmentShotTrackingBinding mcBinding;

  /**
   * The empty constructor required for fragment use
   */
  public ShotTrackingFragment ()
  {
    // Required empty public constructor
  }

  /**
   * On create that uses the parent on create
   * @param savedInstanceState If the fragment is being re-created from
   * a previous saved state, this is the state.
   */
  @Override
  public void onCreate (Bundle savedInstanceState)
  {
    super.onCreate (savedInstanceState);
  }

  /**
   * The main functionality of the shot tracking fragment
   * @param inflater The LayoutInflater object that can be used to inflate
   * any views in the fragment,
   * @param container If non-null, this is the parent view that the fragment's
   * UI should be attached to.  The fragment should not add the view itself,
   * but this can be used to generate the LayoutParams of the view.
   * @param savedInstanceState If non-null, this fragment is being re-constructed
   * from a previous saved state as given here.
   *
   * @return the binding view of our fragment
   */
  @Override
  public View onCreateView (LayoutInflater inflater, ViewGroup container,
      Bundle savedInstanceState)
  {
    mcBinding = edu.pacificu.cs.cs325.tennisapp.databinding.
        FragmentShotTrackingBinding.inflate (getLayoutInflater ());
    View view = mcBinding.getRoot ();
    return view;
  }

  /**
   * destroys the fragment so it is not running in the background
   */
  @Override
  public void onDestroyView ()
  {
    super.onDestroyView ();
  }

  /**
   * Could also be used for functionality of the fragment
   * @param view The View returned by {@link #onCreateView(LayoutInflater, ViewGroup, Bundle)}.
   * @param savedInstanceState If non-null, this fragment is being re-constructed
   * from a previous saved state as given here.
   */
  @Override
  public void onViewCreated (@NonNull View view,
      @Nullable Bundle savedInstanceState)
  {
    super.onViewCreated (view, savedInstanceState);
  }
}