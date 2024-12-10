package edu.pacificu.cs.cs325.tennisapp;

import android.app.SearchManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorListener;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.net.URL;

import edu.pacificu.cs.cs325.tennisapp.databinding.ActivityDataTransferBinding;
import edu.pacificu.cs.cs325.tennisapp.databinding.ActivityMainBinding;

/**
 * This is our data transfer activity used to share data to other apps such as google, and stores
 * our temperature sensor
 *
 * @author Jake Gallagher
 */
public class DataTransfer extends AppCompatActivity
    implements SensorEventListener
{

  private ActivityDataTransferBinding mcBinding;
  private SensorManager sensorManager;
  private Sensor temperature;
  private float ambient_temperature;

  /**
   * On create handles most of our functionality of our data transfer
   * @param savedInstanceState If the activity is being re-initialized after
   *     previously being shut down then this Bundle contains the data it most
   *     recently supplied in {@link #onSaveInstanceState}.  <b><i>Note: Otherwise it is null.</i></b>
   *
   */
  @Override
  protected void onCreate (Bundle savedInstanceState)
  {
    super.onCreate (savedInstanceState);
    EdgeToEdge.enable (this);
    setContentView (R.layout.activity_data_transfer);
    ViewCompat.setOnApplyWindowInsetsListener (findViewById (R.id.main),
        (v, insets) -> {
          Insets systemBars = insets.getInsets (
              WindowInsetsCompat.Type.systemBars ());
          v.setPadding (systemBars.left, systemBars.top, systemBars.right,
              systemBars.bottom);
          return insets;
        });

    mcBinding = ActivityDataTransferBinding.inflate (getLayoutInflater ());
    View view = mcBinding.getRoot ();
    setContentView (view);

    mcBinding.btnSend.setOnClickListener ((v -> {
      Intent browserIntent = new Intent (Intent.ACTION_WEB_SEARCH);
      browserIntent.putExtra (SearchManager.QUERY,
          mcBinding.editGoogleText.getText ().toString ());
      startActivity (browserIntent);
    }));

    sensorManager = (SensorManager) getSystemService (SENSOR_SERVICE);
    temperature = sensorManager.getDefaultSensor (
        Sensor.TYPE_AMBIENT_TEMPERATURE);

    mcBinding.btnSendBackToMain.setOnClickListener (new View.OnClickListener ()
    {
      /**
       * This is a onClick function that overrides the main onClick to store our
       * activity result launcher
       * @param v The view that was clicked.
       */
      @Override
      public void onClick (View v)
      {
        Intent sendIntent = new Intent ();
        sendIntent.putExtra (Intent.EXTRA_TEXT,
            String.valueOf (ambient_temperature) + " °C");
        setResult (RESULT_OK, sendIntent);
        finish ();
      }
    });

  }

  /**
   * Used for our temperature sensor. If the temperature accuracy has changed, this function
   * captures the change
   * @param sensor
   * @param accuracy The new accuracy of this sensor, one of
   *         {@code SensorManager.SENSOR_STATUS_*}
   */
  @Override
  public final void onAccuracyChanged (Sensor sensor, int accuracy)
  {
    // Do something here if sensor accuracy changes.
  }

  /**
   * This is the main functionality for our sensor. This holds the value when the sensor/temp
   * has changed and reports that change constantly to the text view box where it is stored
   * @param event the {@link android.hardware.SensorEvent SensorEvent}.
   */
  @Override
  public final void onSensorChanged (SensorEvent event)
  {
    // Do something with this sensor data.
    ambient_temperature = event.values[0];
    mcBinding.tvTempInput.setText (String.valueOf (ambient_temperature));
  }

  /**
   * This is a on resume which will hold the temperature if it is has changed
   */
  protected void onResume ()
  {
    // Register a listener for the sensor.
    super.onResume ();
    sensorManager.registerListener (this, temperature,
        SensorManager.SENSOR_DELAY_NORMAL);
  }

  /**
   * This onPause will unregister the listener of our sensor to make sure that it is not running in
   * the background of other other fragments and activities
   */
  @Override
  protected void onPause ()
  {
    // Be sure to unregister the sensor when the activity pauses.
    super.onPause ();
    sensorManager.unregisterListener (this);
  }
}