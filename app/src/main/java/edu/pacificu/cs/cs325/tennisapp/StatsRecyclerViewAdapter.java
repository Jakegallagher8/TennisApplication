package edu.pacificu.cs.cs325.tennisapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class StatsRecyclerViewAdapter
    extends RecyclerView.Adapter<StatsRecyclerViewAdapter.ViewHolder>
{
  private ArrayList<String> mcData;

  public StatsRecyclerViewAdapter (ArrayList<String> data)
  {
    this.mcData = data;
  }

  @NonNull
  @Override
  public StatsRecyclerViewAdapter.ViewHolder onCreateViewHolder (
      @NonNull ViewGroup parent, int viewType)
  {
    View view = LayoutInflater.from (parent.getContext ())
        .inflate (R.layout.display_player_stats, parent, false);
    ViewHolder holder = new ViewHolder (view);
    return holder;
  }

  @Override
  public void onBindViewHolder (
      @NonNull StatsRecyclerViewAdapter.ViewHolder holder, int position)
  {
    holder.mcStatType = mcData.get (position);
    holder.bindData ();
  }

  @Override
  public int getItemCount ()
  {
    return mcData.size ();
  }

  public static class ViewHolder extends RecyclerView.ViewHolder
  {
    private String mcStatType;
    private TextView mcTvStatType;
    private TextView mcTvStatData;

    public ViewHolder (@NonNull View itemView)
    {
      super (itemView);
    }

    public void bindData ()
    {
      if (null == mcTvStatType)
      {
        mcTvStatType = (TextView) itemView.findViewById (R.id.tvStatType);
      }
      if (null == mcTvStatData)
      {
        mcTvStatData = (TextView) itemView.findViewById (R.id.tvStatData);
      }
      mcTvStatType.setText (mcStatType.toString ());
      mcTvStatData.setText ("");
    }
  }
}
