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

public class DataTransfer extends AppCompatActivity implements SensorEventListener {

    private ActivityDataTransferBinding mcBinding;
    private SensorManager sensorManager;
    private Sensor temperature;
    private float ambient_temperature;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_data_transfer);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mcBinding = ActivityDataTransferBinding.inflate(getLayoutInflater());
        View view = mcBinding.getRoot();
        setContentView(view);

        mcBinding.btnSend.setOnClickListener((v ->{
            Intent browserIntent = new Intent(Intent.ACTION_WEB_SEARCH);
            browserIntent.putExtra(SearchManager.QUERY, mcBinding.editGoogleText.getText().toString());
            startActivity(browserIntent);
        }));

        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        temperature = sensorManager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE);

        mcBinding.btnSendBackToMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent sendIntent = new Intent();
                sendIntent.putExtra(Intent.EXTRA_TEXT,
                        String.valueOf(ambient_temperature) + " °C");
                setResult (RESULT_OK, sendIntent);
                finish();
            }
        });

    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Do something here if sensor accuracy changes.
    }

    @Override
    public final void onSensorChanged(SensorEvent event) {
        // Do something with this sensor data.
        ambient_temperature = event.values[0];
        mcBinding.tvTempInput.setText(String.valueOf(ambient_temperature));
    }


    protected void onResume() {
        // Register a listener for the sensor.
        super.onResume();
        sensorManager.registerListener(this, temperature, SensorManager.SENSOR_DELAY_NORMAL);
    }

    @Override
    protected void onPause() {
        // Be sure to unregister the sensor when the activity pauses.
        super.onPause();
        sensorManager.unregisterListener(this);
    }
}