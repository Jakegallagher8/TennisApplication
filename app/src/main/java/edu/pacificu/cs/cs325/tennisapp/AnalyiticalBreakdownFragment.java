package edu.pacificu.cs.cs325.tennisapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.text.DecimalFormat;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.pacificu.cs.cs325.tennisapp.databinding.FragmentAnalyiticalBreakdownBinding;

/**
 * Class for our analytical breakdown fragment.
 */
public class AnalyiticalBreakdownFragment extends Fragment
{

  private FragmentAnalyiticalBreakdownBinding mcBinding;
  private MainActivity main;
  private String mP1First;
  private String mP1Lead;
  private String mP1Tight;
  private String mP1Behind;
  private String mP1Break;
  private String mP1Deuce;
  private String mP2First;
  private String mP2Lead;
  private String mP2Tight;
  private String mP2Behind;
  private String mP2Break;
  private String mP2Deuce;
  private DecimalFormat doubleFormat;

  /**
   * Empty Constructor for our fragment
   */
  public AnalyiticalBreakdownFragment ()
  {
    // Required empty public constructor
  }

  /**
   * On Create function for our app, calls the parent on create function
   * @param savedInstanceState If the fragment is being re-created from
   * a previous saved state, this is the state.
   */
  @Override
  public void onCreate (Bundle savedInstanceState)
  {
    super.onCreate (savedInstanceState);
  }

  /**
   * Where our main functionality goes into for fragment use.
   * @param inflater The LayoutInflater object that can be used to inflate
   * any views in the fragment,
   * @param container If non-null, this is the parent view that the fragment's
   * UI should be attached to.  The fragment should not add the view itself,
   * but this can be used to generate the LayoutParams of the view.
   * @param savedInstanceState If non-null, this fragment is being re-constructed
   * from a previous saved state as given here.
   *
   * @return the binding view back to the main activity
   */
  @Override
  public View onCreateView (LayoutInflater inflater, ViewGroup container,
      Bundle savedInstanceState)
  {
    //        cExec = Executors.newFixedThreadPool (2);
    //        cExec.execute (() -> {
    //            theDAO = new TennisDBDAO ();
    //            theDAO.openDB ();
    //        });

    mcBinding = edu.pacificu.cs.cs325.tennisapp.databinding.
        FragmentAnalyiticalBreakdownBinding.inflate (getLayoutInflater ());
    View view = mcBinding.getRoot ();

    doubleFormat = new DecimalFormat ("#.###");

    main = (MainActivity) getActivity ();

    if (main != null)
    {
      mcBinding.tvP1Name.setText (main.playerOne.getmName ());
      mcBinding.tvP2Name.setText (main.playerTwo.getmName ());
      //playerOneID = theDAO.getPlayerID (main.playerOne.getmName ());
      //playerTwoID = theDAO.getPlayerID (main.playerTwo.getmName ());

      mP1First = String.valueOf (doubleFormat.format (
          main.theMatch.calculatePlayerServePercent (main.playerOne)));
      mP1Lead = String.valueOf (doubleFormat.format (
          main.theMatch.calculateWithLeadWon (main.playerOne)));
      mP1Tight = String.valueOf (doubleFormat.format (
          main.theMatch.calculateWithTightWon (main.playerOne)));
      mP1Behind = String.valueOf (doubleFormat.format (
          main.theMatch.calculateWithBehindWon (main.playerOne)));
      mP1Break = String.valueOf (doubleFormat.format (
          main.theMatch.calculateBreakpointPercent (main.playerOne)));
      mP1Deuce = String.valueOf (doubleFormat.format (
          main.theMatch.calculateDeucePercent (main.playerOne)));

      mP2First = String.valueOf (doubleFormat.format (
          main.theMatch.calculatePlayerServePercent (main.playerTwo)));
      mP2Lead = String.valueOf (doubleFormat.format (
          main.theMatch.calculateWithLeadWon (main.playerTwo)));
      mP2Tight = String.valueOf (doubleFormat.format (
          main.theMatch.calculateWithTightWon (main.playerTwo)));
      mP2Behind = String.valueOf (doubleFormat.format (
          main.theMatch.calculateWithBehindWon (main.playerTwo)));
      mP2Break = String.valueOf (doubleFormat.format (
          main.theMatch.calculateBreakpointPercent (main.playerTwo)));
      mP2Deuce = String.valueOf (doubleFormat.format (
          main.theMatch.calculateDeucePercent (main.playerTwo)));

      mcBinding.tvP1FirstServePercent.setText (mP1First);
      mcBinding.tvP1WithLeadWonPercentage.setText (mP1Lead);
      mcBinding.tvP1WithTightWonPercentage.setText (mP1Tight);
      mcBinding.tvP1WithBehindWonPercentage.setText (mP1Behind);
      mcBinding.tvP1BreakpointPercentage.setText (mP1Break);
      mcBinding.tvP1DeucepointPercentage.setText (mP1Deuce);

      mcBinding.tvP2FirstServePercent.setText (mP2First);
      mcBinding.tvP2WithLeadWonPercentage.setText (mP2Lead);
      mcBinding.tvP2WithTightWonPercentage.setText (mP2Tight);
      mcBinding.tvP2WithBehindWonPercentage.setText (mP2Behind);
      mcBinding.tvP2BreakpointPercentage.setText (mP2Break);
      mcBinding.tvP2DeucepointPercentage.setText (mP2Deuce);

      //    cExec.execute (() -> {
      //        playerOneID = theDAO.getPlayerID (main.playerOne.getmName ());
      //        playerTwoID = theDAO.getPlayerID (main.playerTwo.getmName ());
      //
      //        mP1First = String.valueOf (theDAO.getServePercentMatch
      //            (main.theMatch.getmMUID (), playerOneID));
      //        mP1Lead = String.valueOf (theDAO.getLeadPercentMatch
      //            (main.theMatch.getmMUID (), playerOneID));
      //        //mP1Tight = String.valueOf (theDAO.getTightPercentMatch
      //            //(main.theMatch.getmMUID (), playerOneID));
      //        mP1Behind = String.valueOf (theDAO.getBehindPercentMatch
      //            (main.theMatch.getmMUID (), playerOneID));
      //        mP1Break = String.valueOf (theDAO.getBreakpointPercentMatch
      //            (main.theMatch.getmMUID (), playerOneID));
      //        mP1Deuce = String.valueOf (theDAO.getDeucePercentMatch
      //            (main.theMatch.getmMUID (), playerOneID));
      //
      //        mP2First = String.valueOf (theDAO.getServePercentMatch
      //            (main.theMatch.getmMUID (), playerTwoID));
      //        mP2Lead = String.valueOf (theDAO.getLeadPercentMatch
      //            (main.theMatch.getmMUID (), playerTwoID));
      //        //mP2Tight = String.valueOf (theDAO.getTightPercentMatch
      //            //(main.theMatch.getmMUID (), playerTwoID));
      //        mP2Behind = String.valueOf (theDAO.getBehindPercentMatch
      //            (main.theMatch.getmMUID (), playerTwoID));
      //        mP2Break = String.valueOf (theDAO.getBreakpointPercentMatch
      //            (main.theMatch.getmMUID (), playerTwoID));
      //        mP2Deuce = String.valueOf (theDAO.getDeucePercentMatch
      //            (main.theMatch.getmMUID (), playerTwoID));
      //    });
    }

    return view;
  }

  /**
   * Calls the parent class of onViewCreated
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

  /**
   * Destroys the view once the fragment has been left
   */
  @Override
  public void onDestroyView ()
  {
    super.onDestroyView ();
  }
}