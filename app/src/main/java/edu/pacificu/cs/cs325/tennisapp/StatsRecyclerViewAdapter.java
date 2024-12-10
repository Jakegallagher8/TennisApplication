package edu.pacificu.cs.cs325.tennisapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

/**
 * The class used for our shot tracking fragment
 */

public class StatsRecyclerViewAdapter
    extends RecyclerView.Adapter<StatsRecyclerViewAdapter.ViewHolder>
{
  private ArrayList<String> mcData;

  /**
   * This is the constructor used for the class
   * @param data is the string used to populate the recycler view
   */
  public StatsRecyclerViewAdapter (ArrayList<String> data)
  {
    this.mcData = data;
  }

  /**
   * This is the function used to create bindings, and where the view is created and stored
   * @param parent The ViewGroup into which the new View will be added after it is bound to
   *               an adapter position.
   * @param viewType The view type of the new View.
   *
   * @return the binding view of the fragment
   */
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

  /**
   * This is the function that manipulates and changes the holder
   * @param holder The ViewHolder which should be updated to represent the contents of the
   *        item at the given position in the data set.
   * @param position The position of the item within the adapter's data set.
   */
  @Override
  public void onBindViewHolder (
      @NonNull StatsRecyclerViewAdapter.ViewHolder holder, int position)
  {
    holder.mcStatType = mcData.get (position);
    holder.bindData ();
  }

  /**
   * gets the number of items
   * @return the number of items in the arraylist
   */
  @Override
  public int getItemCount ()
  {
    return mcData.size ();
  }

  /**
   * This is the functionality for the ViewHolder class
   */
  public static class ViewHolder extends RecyclerView.ViewHolder
  {
    private String mcStatType;
    private TextView mcTvStatType;
    private TextView mcTvStatData;

    /**
     * This is the function used for the viewHolder which we call from the parent
     * @param itemView the view that you are using
     */
    public ViewHolder (@NonNull View itemView)
    {
      super (itemView);
    }

    /**
     * this is the function used to bind data to the recycler view
     */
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
