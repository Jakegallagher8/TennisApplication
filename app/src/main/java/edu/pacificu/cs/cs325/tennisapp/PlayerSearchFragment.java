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

import edu.pacificu.cs.cs325.tennisapp.databinding.FragmentPlayerSearchBinding;

public class PlayerSearchFragment extends Fragment {
    private Button btnTakePicture;
    private FragmentPlayerSearchBinding mcBinding;


    public PlayerSearchFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @OptIn(markerClass = ExperimentalGetImage.class) @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        mcBinding = edu.pacificu.cs.cs325.tennisapp.databinding.FragmentPlayerSearchBinding.inflate(
            getLayoutInflater());
        View view = mcBinding.getRoot();

        mcBinding.btnSeePlayerStats.setOnClickListener ((v) -> {
            getActivity ().getSupportFragmentManager ().beginTransaction ().setReorderingAllowed (true).add (R.id.fragment_container_view, PlayerStatisticsFragment.class, null).commit ();
        });

        mcBinding.btnTakePlayerProfilePicture.setOnClickListener((v) -> {
            getActivity().getSupportFragmentManager().beginTransaction().setReorderingAllowed(true).add (R.id.fragment_container_view, TakePlayerPictureFragment.class, null).commit ();
        });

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
    }
}