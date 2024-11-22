package edu.pacificu.cs.cs325.tennisapp;

import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.media.Image;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.segmentation.Segmentation;
import com.google.mlkit.vision.segmentation.Segmenter;
import com.google.mlkit.vision.segmentation.selfie.SelfieSegmenterOptions;

import java.io.ByteArrayOutputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class TakePicture extends AppCompatActivity {

    private ActivityResultLauncher<String> mCameraPermissionRequest;
    private boolean mbCameraPermissions;
    private ListenableFuture<ProcessCameraProvider> mcCameraProviderFuture;
    private ImageCapture mcImageCapture;
    private PreviewView mcPreviewView;
    private ScheduledExecutorService mcCameraBackgroundExecutor;
    private Button mcTakePicture;
    private ImageView mcImgView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_take_picture);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mbCameraPermissions = false;
        mcTakePicture = findViewById(R.id.btnTakePicture);
        mcImgView = findViewById (R.id.pictureView);

        mCameraPermissionRequest =
                registerForActivityResult(new ActivityResultContracts
                                .RequestPermission(), result -> {
                            if (result) {
                                // cameraAccessGranted!
                                mbCameraPermissions = true;
                            } else {
                                // No camera access granted.
                                mbCameraPermissions = false;
                            }
                        }
                );

        mcCameraProviderFuture = ProcessCameraProvider.getInstance(this);
        mcCameraProviderFuture.addListener(() -> {
            try {
                ProcessCameraProvider cameraProvider = mcCameraProviderFuture.get();
                bindPreview(cameraProvider);  // setup camera in the future
            } catch (ExecutionException | InterruptedException e) {
                // No errors need to be handled for this Future.
                // This should never be reached.
            }
        }, ContextCompat.getMainExecutor(this));

        mcTakePicture.setOnClickListener((view ->{
            ByteArrayOutputStream byteArrayStream = new ByteArrayOutputStream();
            ImageCapture.OutputFileOptions outputFileOptions =
                    new ImageCapture.OutputFileOptions.Builder(byteArrayStream).build();
            mcCameraBackgroundExecutor =
                    Executors.newSingleThreadScheduledExecutor();

            mcImageCapture.takePicture(outputFileOptions,
                    mcCameraBackgroundExecutor,
                    new ImageCapture.OnImageSavedCallback() {
                        @Override
                        public void onImageSaved(ImageCapture.OutputFileResults outputFileResults) {
                            // the image is in byteArrayStream!
                            Log.d("Camera:", "Took a picture!");

                            SelfieSegmenterOptions options =
                                    new SelfieSegmenterOptions.Builder()
                                            .setDetectorMode(SelfieSegmenterOptions.SINGLE_IMAGE_MODE)
                                            .enableRawSizeMask()
                                            .build();
                            Segmenter segmenter = Segmentation.getClient(options);


                            runOnUiThread( () -> {
                                mcImgView.setImageBitmap (
                                        BitmapFactory.decodeByteArray (byteArrayStream.toByteArray (),
                                                0,byteArrayStream.toByteArray ().length));});
                        }

                        @Override
                        public void onError(ImageCaptureException error) {
                            Log.d("Camera: ", "error!" + error.toString());
                        }
                    }
            );

        }));

    }

    protected void onPause() {
        super.onPause();
        if ( null != mcCameraBackgroundExecutor ) {
            mcCameraBackgroundExecutor.shutdown();
            mcCameraBackgroundExecutor = null;
        }
    }

    private void checkPermissions() {
        // Since we want the Preview of the camera to be visible as soon as we
        // launch the activity, call this in onCreate()
        //
        // In other situations you might wait until a button click to ask.
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.CAMERA) !=
                PackageManager.PERMISSION_GRANTED)
        {
            mCameraPermissionRequest.launch(android.Manifest.permission.CAMERA);
        }
    }

    void bindPreview(@NonNull ProcessCameraProvider cameraProvider) {
        checkPermissions ();
        mcImageCapture =
                new ImageCapture.Builder()
                        .setTargetRotation(getDisplay().getRotation())
                        .build();
        Preview preview = new Preview.Builder()
                .build();
        CameraSelector cameraSelector = new CameraSelector.Builder()
                .requireLensFacing(CameraSelector.LENS_FACING_BACK)
                .build();
        preview.setSurfaceProvider(mcPreviewView.getSurfaceProvider());
        Camera camera = cameraProvider.bindToLifecycle(this,
                cameraSelector, preview, mcImageCapture);
    }

}