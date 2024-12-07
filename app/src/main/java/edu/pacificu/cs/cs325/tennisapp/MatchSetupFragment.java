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
        main.theMatch = new ViewModelProvider (getActivity ()).get (Match.class);
        main.theFormat = new ViewModelProvider (getActivity ()).get (MatchFormat.class);
        // owner: getActivity() is MainActivity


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
            main.theFormat.setMbAdvantage
                (mcBinding.checkAdvantage.isChecked ());
            main.theFormat.setMbSuperTiebreak
                (mcBinding.checkSuperTieBreak.isChecked ());

            main.playerOne = new Player ();
            main.playerOne.setmName (mcBinding.editP1Name.getText ().toString ());
            main.playerOne.setmTeam (mcBinding.editP1Team.getText ().toString ());
            try
            {
                main.playerOne.setmYear (Integer.parseInt
                    (mcBinding.editP1Year.getText ().toString ()));
            }
            catch (NumberFormatException e) {
                main.playerOne.setmYear (2000);
            }
            main.playerOne.setmHandedness
                (mcBinding.editP1Hand.getText ().toString ());

            main.playerTwo = new Player ();
            main.playerTwo.setmName (mcBinding.editP2Name.getText ().toString ());
            main.playerTwo.setmTeam (mcBinding.editP2Team.getText ().toString ());
            try
            {
                main.playerTwo.setmYear (Integer.parseInt
                    (mcBinding.editP2Year.getText ().toString ()));
            }
            catch (NumberFormatException e) {
                main.playerTwo.setmYear (2000);
            }
            main.playerTwo.setmHandedness
                (mcBinding.editP2Hand.getText ().toString ());
            main.theMatch.addPlayers (main.playerOne, main.playerTwo);
            main.theMatch.setFormat (main.theFormat);
        });

    }


}