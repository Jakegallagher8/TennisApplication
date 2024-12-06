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
    private Match theMatch;
    private MatchFormat theFormat;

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
        super.onViewCreated (view, savedInstanceState);
        theMatch = new ViewModelProvider (getActivity ()).get(Match.class);
        theFormat = new ViewModelProvider (getActivity ()).get(MatchFormat.class);
        // owner: getActivity() is MainActivity


        mcBinding.btnSetupMatch.setOnClickListener ((v) -> {
            theFormat.setmFormatName (mcBinding.editFormatName.getText ().toString ());

            try
            {
                theFormat.setmTibreakTo (Integer.parseInt (
                    mcBinding.editTiebreakTo.getText ().toString ()));
            }
            catch (NumberFormatException e) {
                theFormat.setmTibreakTo (7);
            }
            try
            {
                theFormat.setmNumSets (Integer.parseInt
                    (mcBinding.editBestOfSetsNumber.getText ().toString ()));
            }
            catch (NumberFormatException e) {
                theFormat.setmNumSets (3);
            }

        });

    }


}