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

import java.util.ArrayList;

import edu.pacificu.cs.cs325.tennisapp.databinding.FragmentPlayerStatisticsBinding;

public class PlayerStatisticsFragment extends Fragment
{
  private FragmentPlayerStatisticsBinding mcBinding;
  private RecyclerView mcRVStats;
  private RecyclerView mcRVStatsFiltered;
  private StatsRecyclerViewAdapter mcAdapter;
  private ArrayList<String> mcStatTypeList;

  public PlayerStatisticsFragment ()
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
    mcBinding = edu.pacificu.cs.cs325.tennisapp.databinding.FragmentPlayerStatisticsBinding.inflate(
        getLayoutInflater());
    View view = mcBinding.getRoot();

    mcRVStats = mcBinding.rvLatestMatch;
    mcRVStats.setHasFixedSize(true);
    mcRVStats.setLayoutManager(new LinearLayoutManager (this.requireActivity ()));

    mcRVStatsFiltered = mcBinding.rvFilteredMatch;
    mcRVStatsFiltered.setHasFixedSize(true);
    mcRVStatsFiltered.setLayoutManager(new LinearLayoutManager (this.requireActivity ()));

    mcStatTypeList = new ArrayList<> ();
    buildStatTypeList (mcStatTypeList);

//    mcRVStats.setHasFixedSize(true);
//    mcRVStats.setLayoutManager(new LinearLayoutManager (this.requireActivity ()));
//
//    mcStatTypeList = new ArrayList<> ();
//    buildStatTypeList (mcStatTypeList);

    return view;
  }

  public void onResume ()
  {
    super.onResume ();
    mcAdapter = new StatsRecyclerViewAdapter (mcStatTypeList);
    mcRVStats.setAdapter(mcAdapter);
    mcRVStatsFiltered.setAdapter (mcAdapter);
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

    mcBinding.cbtnLast5.setOnClickListener ((v) -> {

    });

    mcBinding.cbtnLast10.setOnClickListener ((v) -> {

    });

    mcBinding.cbtnLH.setOnClickListener ((v) -> {

    });

    mcBinding.cbtnSpecificYear.setOnClickListener ((v) -> {

    });

    mcBinding.cbtnRH.setOnClickListener ((v) -> {

    });

    mcBinding.cbtnOPS.setOnClickListener ((v) -> {

    });
  }

  private void buildStatTypeList (ArrayList<String> cList) {
    cList.add ("First Serve %");
    cList.add ("Total Points Won");
    cList.add ("Max Pts/Row");
    cList.add ("Max Games/Row");
    cList.add ("Points Won 1st");
    cList.add ("Points Won Receiving");
    cList.add ("Breakpoints Saved");
    cList.add ("Breakpoints Converted");
  }
}