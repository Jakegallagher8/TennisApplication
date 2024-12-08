package edu.pacificu.cs.cs325.tennisapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import org.jetbrains.annotations.NotNull;

import edu.pacificu.cs.cs325.tennisapp.databinding.FragmentMatchSetupBinding;

public class MatchSetupFragment extends Fragment {
    private FragmentMatchSetupBinding mcBinding;

    public MatchSetupFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        //return inflater.inflate(R.layout.fragment_match_setup, container, false);
        mcBinding = edu.pacificu.cs.cs325.tennisapp.databinding.FragmentMatchSetupBinding.inflate(
            getLayoutInflater());
        View view = mcBinding.getRoot();

        return view;
    }

    @Override
    public void onViewCreated (@NonNull View view,
        @Nullable Bundle savedInstanceState)
    {
        MainActivity main = (MainActivity)getActivity ();
        super.onViewCreated (view, savedInstanceState);
        // owner: getActivity() is MainActivity
        setupDisplay ();

        mcBinding.btnSetupMatch.setOnClickListener ((v) -> {
            main.theFormat.setmFormatName
                (mcBinding.editFormatName.getText ().toString ());

            try
            {
                main.theFormat.setmTibreakTo (Integer.parseInt (
                    mcBinding.editTiebreakTo.getText ().toString ()));
            }
            catch (NumberFormatException e) {
                main.theFormat.setmTibreakTo (7);
            }
            try
            {
                main.theFormat.setmNumSets (Integer.parseInt
                    (mcBinding.editBestOfSetsNumber.getText ().toString ()));
            }
            catch (NumberFormatException e) {
                main.theFormat.setmNumSets (3);
            }
            try
            {
                main.theFormat.setmGamesInSet (Integer.parseInt
                    (mcBinding.editBestOfGames.getText ().toString ()));
            }
            catch (NumberFormatException e) {
                main.theFormat.setmGamesInSet (6);
            }

            main.playerOne = new Player ();
            main.playerOne.setmName (mcBinding.editP1Name.getText ().toString ());
            if (mcBinding.editP1Name.getText ().toString ().equals ("")) {
                main.playerOne.setmName ("PlayerOne");
            }
            main.playerOne.setmTeam (mcBinding.editP1Team.getText ().toString ());
            try
            {
                main.playerOne.setmYear (Integer.parseInt
                    (mcBinding.editP1Year.getText ().toString ()));
            }
            catch (NumberFormatException e) {
                main.playerOne.setmYear (0);
            }
            main.playerOne.setmHandedness
                (mcBinding.editP1Hand.getText ().toString ());

            main.playerTwo = new Player ();
            main.playerTwo.setmName (mcBinding.editP2Name.getText ().toString ());
            if (mcBinding.editP2Name.getText ().toString ().equals ("")) {
                main.playerTwo.setmName ("PlayerTwo");
            } else if (mcBinding.editP2Name.getText ().toString ()
                .equals (main.playerOne.getmName ())) {
                main.playerTwo.setmName (mcBinding.editP2Name.getText ()
                    .toString () + "(1)");
            }
            main.playerTwo.setmTeam (mcBinding.editP2Team.getText ().toString ());
            try
            {
                main.playerTwo.setmYear (Integer.parseInt
                    (mcBinding.editP2Year.getText ().toString ()));
            }
            catch (NumberFormatException e) {
                main.playerTwo.setmYear (0);
            }
            main.playerTwo.setmHandedness
                (mcBinding.editP2Hand.getText ().toString ());
            main.theMatch = new Match ();
            main.theMatch.addPlayers (main.playerOne, main.playerTwo);
            main.theMatch.setFormat (main.theFormat);
            Set newSet = new Set (0, 0, 0);
            main.theMatch.addSet (newSet);
            Game newGame = new Game (0, main.playerOne, 0, 0);
            main.theMatch.getmSets ().get (0).addGame (newGame);
            setupDisplay ();
        });

    }

    @Override
    public void onDestroyView ()
    {
        super.onDestroyView ();
    }

    private void setupDisplay () {
        MainActivity main = (MainActivity)getActivity ();

        if (!(main.playerOne.getmName () == null ||
            main.playerOne.getmName ().isEmpty ())) {
            mcBinding.editP1Name.setText (main.playerOne.getmName ());
        }
        if (!(main.playerOne.getmTeam () == null ||
            main.playerOne.getmTeam ().isEmpty())) {
            mcBinding.editP1Team.setText (main.playerOne.getmTeam ());
        }
        if (main.playerOne.getmYear () != 0) {
            mcBinding.editP1Year.setText
                (String.valueOf (main.playerOne.getmYear ()));
        }
        if (!(main.playerOne.getmHandedness () == null ||
            main.playerOne.getmHandedness ().isEmpty())) {
            mcBinding.editP1Hand.setText (main.playerOne.getmHandedness ());
        }
        if (!(main.playerTwo.getmName () == null ||
            main.playerTwo.getmName ().isEmpty ())) {
            mcBinding.editP2Name.setText (main.playerTwo.getmName ());
        }
        if (!(main.playerTwo.getmTeam () == null ||
            main.playerTwo.getmTeam ().isEmpty())) {
            mcBinding.editP2Team.setText (main.playerTwo.getmTeam ());
        }
        if (main.playerTwo.getmYear () != 0) {
            mcBinding.editP2Year.setText
                (String.valueOf (main.playerTwo.getmYear ()));
        }
        if (!(main.playerTwo.getmHandedness () == null ||
            main.playerTwo.getmHandedness ().isEmpty())) {
            mcBinding.editP2Hand.setText (main.playerTwo.getmHandedness ());
        }
        if (!(main.theFormat.getmFormatName () == null ||
            main.theFormat.getmFormatName ().isEmpty())) {
            mcBinding.editFormatName.setText (main.theFormat.getmFormatName ());
        }
        if (!(main.theFormat.getmTibreakTo () == null ||
            main.theFormat.getmTibreakTo () == 7)) {
            mcBinding.editTiebreakTo.setText
                (String.valueOf (main.theFormat.getmTibreakTo ()));
        }
        if (main.theFormat.getmNumSets () != null) {
            mcBinding.editBestOfSetsNumber.setText
                (String.valueOf (main.theFormat.getmNumSets ()));
        }
        if (main.theFormat.getmGamesInSet () != null) {
            mcBinding.editBestOfGames.setText
                (String.valueOf (main.theFormat.getmGamesInSet ()));
        }
    }


}