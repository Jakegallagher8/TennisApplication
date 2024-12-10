package edu.pacificu.cs.cs325.tennisapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.camera.core.ExperimentalGetImage;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.pacificu.cs.cs325.tennisapp.databinding.FragmentPlayerSearchBinding;

/**
 * This is the player search fragment
 */
public class PlayerSearchFragment extends Fragment
{
  private Button btnTakePicture;
  private FragmentPlayerSearchBinding mcBinding;
  private TennisDBDAO theDAO;
  private Player searchedPlayer;
  private int playerID;

  /**
   * Empty constructor for fragment use
   */
  public PlayerSearchFragment ()
  {
    // Required empty public constructor
  }

  /**
   * The on create that calls the parent function
   * @param savedInstanceState If the fragment is being re-created from
   * a previous saved state, this is the state.
   */
  @Override
  public void onCreate (Bundle savedInstanceState)
  {
    super.onCreate (savedInstanceState);
  }

  /**
   * Where our main functionality of the player search fragment is found
   * @param inflater The LayoutInflater object that can be used to inflate
   * any views in the fragment,
   * @param container If non-null, this is the parent view that the fragment's
   * UI should be attached to.  The fragment should not add the view itself,
   * but this can be used to generate the LayoutParams of the view.
   * @param savedInstanceState If non-null, this fragment is being re-constructed
   * from a previous saved state as given here.
   *
   * @return the binding view of the fragment
   */
  @OptIn (markerClass = ExperimentalGetImage.class)
  @Override
  public View onCreateView (LayoutInflater inflater, ViewGroup container,
      Bundle savedInstanceState)
  {
    MainActivity main = (MainActivity) getActivity ();
    // Inflate the layout for this fragment
    ExecutorService cExec = Executors.newSingleThreadExecutor ();
    cExec.execute (() -> {
      theDAO = new TennisDBDAO ();
      theDAO.openDB ();
    });
    searchedPlayer = new Player ();

    mcBinding = edu.pacificu.cs.cs325.tennisapp.databinding.
        FragmentPlayerSearchBinding.inflate (getLayoutInflater ());
    View view = mcBinding.getRoot ();

    if (main.bmOverlay != null)
    {
      mcBinding.ivPlayerSearchPicture.setImageBitmap (main.bmOverlay);
      //mcBinding.ivPlayerProfilePictureMask.setImageBitmap(maskBitmap);
      mcBinding.ivPlayerSearchPicture.setRotation (90);
    }

    mcBinding.btnSeePlayerStats.setOnClickListener ((v) -> {
      if (main.currentPlayer != null)
      {
        getActivity ().getSupportFragmentManager ().beginTransaction ()
            .setReorderingAllowed (true)
            .add (R.id.fragment_container_view, PlayerStatisticsFragment.class,
                null).commit ();
      }
      else
      {
        CharSequence text = "Must search player to view stats";
        int duration = Toast.LENGTH_SHORT;

        Toast toast = Toast.makeText (main, text, duration);
        toast.show ();
      }
    });

    mcBinding.btnSearchPlayer.setOnClickListener ((v) -> {
      cExec.execute (() -> {
        String noData = "no data returned";
        playerID = theDAO.getPlayerID (
            mcBinding.editPlayerSearch.getText ().toString ());
        searchedPlayer.setmName (theDAO.getPlayerName (playerID));
        searchedPlayer.setmTeam (theDAO.getPlayerTeam (playerID));
        searchedPlayer.setmHandedness (theDAO.getPlayerHandedness (playerID));

        searchedPlayer.setmYear (theDAO.getPlayerYear (playerID));

        if (!searchedPlayer.getmName ().equals (noData))
        {
          main.currentPlayer = searchedPlayer;
        }

        requireActivity ().runOnUiThread (() -> {
          mcBinding.tvNameInsert.setText (searchedPlayer.getmName ());
          mcBinding.tvTeamInsert.setText (searchedPlayer.getmTeam ());
          mcBinding.tvHandednessInsert.setText (
              searchedPlayer.getmHandedness ());
          mcBinding.tvYearInsert.setText (
              String.valueOf (searchedPlayer.getmYear ()));
        });
      });
    });

    mcBinding.btnTakePlayerProfilePicture.setOnClickListener ((v) -> {
      getActivity ().getSupportFragmentManager ().beginTransaction ()
          .setReorderingAllowed (true)
          .add (R.id.fragment_container_view, TakePlayerPictureFragment.class,
              null).commit ();
    });

    return view;
  }

  /**
   * This will destroy the fragment so that it is not running the view in the background
   */
  @Override
  public void onDestroyView ()
  {
    super.onDestroyView ();
  }

  /**
   * This is another function that can be used for functionality required for fragments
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