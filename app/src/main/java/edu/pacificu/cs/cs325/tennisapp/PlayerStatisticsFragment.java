package edu.pacificu.cs.cs325.tennisapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.pacificu.cs.cs325.tennisapp.databinding.FragmentPlayerStatisticsBinding;

/**
 * Class used for our player statistics fragment
 */
public class PlayerStatisticsFragment extends Fragment
{
  private FragmentPlayerStatisticsBinding mcBinding;
  private RecyclerView mcRVStatsFiltered;
  private StatsRecyclerViewAdapter mcAdapter;
  private ArrayList<String> mcStatTypeList;
  private TennisDBDAO theDAO;
  private MainActivity main;
  private DecimalFormat doubleFormat;

  /**
   * Empty constructor required for fragments
   */
  public PlayerStatisticsFragment ()
  {
    // Required empty public constructor
  }

  /**
   * On create for the fragment which calls the parent on create
   * @param savedInstanceState If the fragment is being re-created from
   * a previous saved state, this is the state.
   */
  @Override
  public void onCreate (Bundle savedInstanceState)
  {
    super.onCreate (savedInstanceState);
  }

  /**
   * The main functionality for the player statistics class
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
  @Override
  public View onCreateView (LayoutInflater inflater, ViewGroup container,
      Bundle savedInstanceState)
  {
    mcBinding = edu.pacificu.cs.cs325.tennisapp.databinding.
        FragmentPlayerStatisticsBinding.inflate (getLayoutInflater ());
    View view = mcBinding.getRoot ();

    ExecutorService cExec = Executors.newFixedThreadPool (2);
    cExec.execute (() -> {
      theDAO = new TennisDBDAO ();
      theDAO.openDB ();
    });

    mcRVStatsFiltered = mcBinding.rvFilteredMatch;
    mcRVStatsFiltered.setHasFixedSize (true);
    mcRVStatsFiltered.setLayoutManager (
        new LinearLayoutManager (this.requireActivity ()));

    mcStatTypeList = new ArrayList<> ();
    buildStatTypeList (mcStatTypeList);

    return view;
  }

  /**
   * On resume function that will keep the adapter of the stats in the filter
   */
  public void onResume ()
  {
    super.onResume ();
    mcAdapter = new StatsRecyclerViewAdapter (mcStatTypeList);
    mcRVStatsFiltered.setAdapter (mcAdapter);
  }

  /**
   * Destroys the view of the fragment
   */
  @Override
  public void onDestroyView ()
  {
    super.onDestroyView ();
  }

  /**
   * Also has functionality for our player statistics class
   * @param view The View returned by {@link #onCreateView(LayoutInflater, ViewGroup, Bundle)}.
   * @param savedInstanceState If non-null, this fragment is being re-constructed
   * from a previous saved state as given here.
   */
  @Override
  public void onViewCreated (@NonNull View view,
      @Nullable Bundle savedInstanceState)
  {
    super.onViewCreated (view, savedInstanceState);
    main = (MainActivity) getActivity ();

    mcBinding.tvPlayerName.setText (main.currentPlayer.getmName ());

    mcBinding.btnLastFive.setOnClickListener ((v) -> {
      ExecutorService cExec = Executors.newFixedThreadPool (2);
      cExec.execute (() -> {
        ArrayList<Integer> theMatches = theDAO.getPlayerMatches (
            main.currentPlayer.getmName (), 5);
        mcStatTypeList = displayToRecyle (theMatches);
        requireActivity ().runOnUiThread (() -> {
          mcAdapter = new StatsRecyclerViewAdapter (mcStatTypeList);
          mcRVStatsFiltered.setAdapter (mcAdapter);
        });
      });
    });

    mcBinding.btnLast10.setOnClickListener ((v) -> {
      ExecutorService cExec = Executors.newFixedThreadPool (2);
      cExec.execute (() -> {
        ArrayList<Integer> theMatches = theDAO.getPlayerMatches (
            main.currentPlayer.getmName (), 10);
        mcStatTypeList = displayToRecyle (theMatches);
        requireActivity ().runOnUiThread (() -> {
          mcAdapter = new StatsRecyclerViewAdapter (mcStatTypeList);
          mcRVStatsFiltered.setAdapter (mcAdapter);
        });
      });
    });

  }

  /**
   * Function that builds that statistics outline for our recycler view
   * @param cList the list that holds our structure for our statistics output
   */
  private void buildStatTypeList (ArrayList<String> cList)
  {
    cList.add ("First Serve %");
    cList.add ("With Lead Won %");
    cList.add ("With Tight Won %");
    cList.add ("With Behind Won %");
    cList.add ("Breakpoint %");
    cList.add ("Deucepoint %");
  }

  /**
   * display a set of match data to the recycler view
   *
   * @param matchIds - ids of matched to display
   */
  private ArrayList<String> displayToRecyle (ArrayList<Integer> matchIds)
  {
    ArrayList<String> cList = new ArrayList<> ();
    double firstServe;
    double withLead;
    double withTight;
    double withBehind;
    double breakpoint;
    double deuce;
    int count = 0;

    doubleFormat = new DecimalFormat ("#.###");

    int playerID = theDAO.getPlayerID (main.currentPlayer.getmName ());

    for (int i : matchIds)
    {
      StringBuilder theString = new StringBuilder ();
      //display to recycler view
      firstServe = theDAO.getServePercentMatch (i, playerID);
      withLead = theDAO.getLeadPercentMatch (i, playerID);
      withTight = theDAO.getTightPercentMatch (i, playerID);
      withBehind = theDAO.getBehindPercentMatch (i, playerID);
      breakpoint = theDAO.getBreakpointPercentMatch (i, playerID);
      deuce = theDAO.getDeucePercentMatch (i, playerID);

      //logic for putting the values into the recycler view
      theString.append ("First Serve %: " + doubleFormat.format (firstServe));
      theString.append ("\nWith Lead %: " + doubleFormat.format (withLead));
      theString.append ("\nWith Tight %: " + doubleFormat.format (withTight));
      theString.append ("\nWith Behind %: " + doubleFormat.format (withBehind));
      theString.append (
          "\nBreakpoint Win %: " + doubleFormat.format (breakpoint));
      theString.append ("\nDeuce Win %: " + doubleFormat.format (deuce));
      String theBuilt = theString.toString ();

      cList.add (theBuilt);
    }

    return cList;
  }
}