package edu.pacificu.cs.cs325.tennisapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import edu.pacificu.cs.cs325.tennisapp.databinding.FragmentAnalyiticalBreakdownBinding;

public class AnalyiticalBreakdownFragment extends Fragment {

    private FragmentAnalyiticalBreakdownBinding mcBinding;

    public AnalyiticalBreakdownFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        mcBinding = edu.pacificu.cs.cs325.tennisapp.databinding.FragmentAnalyiticalBreakdownBinding.inflate(
            getLayoutInflater());
        View view = mcBinding.getRoot();
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mcBinding.btnSetTwo.setOnClickListener ((v) -> {

        });

        mcBinding.btnMatch.setOnClickListener ((v) -> {

        });

        mcBinding.btnSetOne.setOnClickListener ((v) -> {

        });

        mcBinding.btnSetThree.setOnClickListener ((v) -> {

        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }
}