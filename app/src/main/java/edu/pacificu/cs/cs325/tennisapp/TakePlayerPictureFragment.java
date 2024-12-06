package edu.pacificu.cs.cs325.tennisapp;

import android.content.pm.PackageManager;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.google.common.util.concurrent.ListenableFuture;

import java.io.ByteArrayOutputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;


public class TakePlayerPictureFragment extends Fragment {
    private ActivityResultLauncher<String> mCameraPermissionRequest;
    public boolean mbCameraPermissions;
    private ListenableFuture<ProcessCameraProvider> mcCameraProviderFuture;
    private ImageCapture mcImageCapture;
    private PreviewView mcPreviewView;
    private ScheduledExecutorService mcCameraBackgroundExecutor;
    private ImageView mcImgView;

    public TakePlayerPictureFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

/*
        mbCameraPermissions = false;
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

        ByteArrayOutputStream byteArrayStream = new ByteArrayOutputStream();
        ImageCapture.OutputFileOptions outputFileOptions =
                new ImageCapture.OutputFileOptions.Builder(byteArrayStream).build();
        mcCameraBackgroundExecutor =
                Executors.newSingleThreadScheduledExecutor();

        mcImageCapture.takePicture(
                mcCameraBackgroundExecutor,
                new ImageCapture.OnImageCapturedCallback() {
                    @Override
                    public void onCaptureSuccess(ImageProxy image) {
                        // the image is in image!
                        Log.d("Camera:", "Took a picture!");
                    }
                    @Override
                    public void onError(ImageCaptureException error) {
                        Log.d("Camera: ", "error!" + error.toString());
                    }
                }
        );

*/
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_take_player_picture, container, false);

    }
/*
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
                PackageManager.PERMISSION_GRANTED) {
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
*/
}