package edu.pacificu.cs.cs325.tennisapp;

import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ExperimentalGetImage;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.graphics.PorterDuffXfermode;
import android.graphics.PorterDuff;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.segmentation.Segmentation;
import com.google.mlkit.vision.segmentation.SegmentationMask;
import com.google.mlkit.vision.segmentation.Segmenter;
import com.google.mlkit.vision.segmentation.selfie.SelfieSegmenterOptions;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

import edu.pacificu.cs.cs325.tennisapp.databinding.FragmentTakePlayerPictureBinding;

/**
 * The class used for our take picture fragment
 */
@ExperimentalGetImage
public class TakePlayerPictureFragment extends Fragment
    implements ImageAnalysis.Analyzer
{
  private ActivityResultLauncher<String> mCameraPermissionRequest;
  private boolean mbCameraPermissions;
  private ListenableFuture<ProcessCameraProvider> mcCameraProviderFuture;
  private ImageCapture mcImageCapture;
  private ScheduledExecutorService mcCameraBackgroundExecutor;
  private FragmentTakePlayerPictureBinding mcBinding;
  private InputImage imageInput;
  private Image mediaImage;
  private ByteArrayOutputStream byteArrayStream = new ByteArrayOutputStream ();
  private ByteBuffer maskBuff;
  private int maskWidth;
  private int maskHeight;

  /**
   * The empty constructor required for fragment use
   * @author Jake Gallagher
   */
  public TakePlayerPictureFragment ()
  {
    // Required empty public constructor
  }

  /**
   * On create that uses the parent on create
   * @param savedInstanceState If the fragment is being re-created from
   * a previous saved state, this is the state.
   */
  @Override
  public void onCreate (Bundle savedInstanceState)
  {
    super.onCreate (savedInstanceState);

  }

  /**
   * The main functionality of our take picture fragment
   * @param inflater The LayoutInflater object that can be used to inflate
   * any views in the fragment,
   * @param container If non-null, this is the parent view that the fragment's
   * UI should be attached to.  The fragment should not add the view itself,
   * but this can be used to generate the LayoutParams of the view.
   * @param savedInstanceState If non-null, this fragment is being re-constructed
   * from a previous saved state as given here.
   *
   * @return the binding view of our fragment
   */
  @Override
  public View onCreateView (LayoutInflater inflater, ViewGroup container,
      Bundle savedInstanceState)
  {
    // Inflate the layout for this fragment
    MainActivity main = (MainActivity) getActivity ();
    mcBinding = FragmentTakePlayerPictureBinding.inflate (getLayoutInflater ());
    View view = mcBinding.getRoot ();

    mbCameraPermissions = false;
    mCameraPermissionRequest = registerForActivityResult (
        new ActivityResultContracts.RequestPermission (), result -> {
          if (result)
          {
            // cameraAccessGranted!
            mbCameraPermissions = true;
          }
          else
          {
            // No camera access granted.
            mbCameraPermissions = false;
          }
        });

    mcCameraProviderFuture = ProcessCameraProvider.getInstance (
        this.requireActivity ());
    mcCameraProviderFuture.addListener (() -> {
      try
      {
        ProcessCameraProvider cameraProvider = mcCameraProviderFuture.get ();
        bindPreview (cameraProvider);  // setup camera in the future
      }
      catch (ExecutionException | InterruptedException e)
      {
        // No errors need to be handled for this Future.
        // This should never be reached.
      }
    }, ContextCompat.getMainExecutor (this.requireActivity ()));

    mcBinding.btnTakePic.setOnClickListener ((v) -> {

      try
      {
        mcCameraBackgroundExecutor =
            Executors.newSingleThreadScheduledExecutor ();

        mcCameraBackgroundExecutor =
            Executors.newSingleThreadScheduledExecutor ();
        mcImageCapture.takePicture (mcCameraBackgroundExecutor,
            new ImageCapture.OnImageCapturedCallback ()
            {
              /**
               * This overrides the parent onCaptureSuccess which will store the image into the
               * ImageProxy used for mask in selfie segmentation
               * @param image The captured image
               */
              @Override
              public void onCaptureSuccess (ImageProxy image)
              {
                // the image is in image!
                Log.d ("Camera:", "Took a picture!");
                Bitmap bitmap = image.toBitmap ();
                bitmap.compress (Bitmap.CompressFormat.PNG, 100,
                    byteArrayStream);

                SelfieSegmenterOptions options =
                    new SelfieSegmenterOptions.Builder ().setDetectorMode
                        (SelfieSegmenterOptions.SINGLE_IMAGE_MODE)
                        .enableRawSizeMask ().build ();

                Segmenter segmenter = Segmentation.getClient (options);

                analyze (image);

                Task<SegmentationMask> result = segmenter.process (imageInput)
                    .addOnSuccessListener (
                        new OnSuccessListener<SegmentationMask> ()
                        {
                          /**
                           * Overrides the on success of the parent function and runs if the input
                           * image is found from the function analyze. Used for selfie segmentation
                           * @param mask the mask created from the imageInput
                           */
                          @Override
                          public void onSuccess (SegmentationMask mask)
                          {
                            Log.d ("Camera:", "In onSuccess");
                            // Task completed successfully
                            // ...
                            maskBuff = mask.getBuffer ();
                            maskWidth = mask.getWidth ();
                            maskHeight = mask.getHeight ();

                            Bitmap maskBitmap = Bitmap.createBitmap (
                                maskColorsFromByteBuffer (maskBuff), maskWidth,
                                maskHeight, Bitmap.Config.ARGB_8888);

                            Bitmap resizedBitmap = Bitmap.createScaledBitmap (
                                maskBitmap, bitmap.getWidth () - 275,
                                bitmap.getHeight () + 375, false);

                            Matrix matrix = new Matrix ();
                            matrix.postRotate (270);
                            Bitmap rotateBitmap = Bitmap.createBitmap (
                                resizedBitmap, 0, 0,
                                resizedBitmap.getWidth (),
                                resizedBitmap.getHeight (), matrix, true);

                            main.bmOverlay = Bitmap.createBitmap (
                                bitmap.getWidth (), bitmap.getHeight (),
                                bitmap.getConfig ());
                            Canvas canvas = new Canvas (main.bmOverlay);
                            canvas.drawBitmap
                                (bitmap, new Matrix (), null);
                            canvas.drawBitmap
                                (rotateBitmap, 0, -25, null);

                            bitmap.recycle ();
                            maskBitmap.recycle ();
                            resizedBitmap.recycle ();

                            getActivity ().runOnUiThread (() -> {
                              mcBinding.ivPlayerProfilePicture.setImageBitmap (
                                  main.bmOverlay);
                              mcBinding.ivPlayerProfilePicture.setRotation (90);
                            });
                          }

                        }).addOnFailureListener (new OnFailureListener ()
                    {
                      /**
                       * If the task fails, it will run this function and handle the exception
                       * @param e the error
                       */
                      @Override
                      public void onFailure (@NonNull Exception e)
                      {
                        // Task failed with an exception
                        // ...
                      }
                    });

              }

              /**
               * Handles the error if the capture is unsuccessful
               * @param error An {@link ImageCaptureException} that contains the type of error, the
               *                  error message and the throwable that caused it.
               */
              @Override
              public void onError (ImageCaptureException error)
              {
                Log.d ("Camera: ", "error!" + error.toString ());
              }
            });

      }
      catch (Exception e)
      {
        throw new RuntimeException (e);
      }
    });

    mcBinding.btnSavePictureProfile.setOnClickListener ((v) -> {
      FragmentManager fragmentManger = main.getSupportFragmentManager ();
      FragmentTransaction fragmentTransaction =
          fragmentManger.beginTransaction ();
      fragmentTransaction.replace (R.id.fragment_container_view,
          new PlayerSearchFragment ());
      fragmentTransaction.commit ();
    });

    return view;
  }

  /**
   * Asks the user for permissions to use the camera
   */
  private void checkPermissions ()
  {
    // Since we want the Preview of the camera to be visible as soon as we
    // launch the activity, call this in onCreate()
    //
    // In other situations you might wait until a button click to ask.
    if (ActivityCompat.checkSelfPermission (this.requireActivity (),
        Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED)
    {
      mCameraPermissionRequest.launch (Manifest.permission.CAMERA);
    }
  }

  /**
   * Binds the image for the view finder
   * @param cameraProvider
   */
  void bindPreview (@NonNull ProcessCameraProvider cameraProvider)
  {
    checkPermissions ();
    mcImageCapture = new ImageCapture.Builder ().setTargetRotation (
        this.requireActivity ().getDisplay ().getRotation ()).build ();
    Preview preview = new Preview.Builder ().build ();
    CameraSelector cameraSelector =
        new CameraSelector.Builder ().requireLensFacing
            (CameraSelector.LENS_FACING_BACK).build ();
    preview.setSurfaceProvider (mcBinding.viewFinder.getSurfaceProvider ());
    Camera camera = cameraProvider.bindToLifecycle
        (this, cameraSelector, preview, mcImageCapture);
  }

  /**
   * Runs if the camera is paused. The background executor will shutdown so it is not running in the
   * background
   */
  public void onPause ()
  {
    super.onPause ();
    if (null != mcCameraBackgroundExecutor)
    {
      mcCameraBackgroundExecutor.shutdown ();
      mcCameraBackgroundExecutor = null;
    }
  }

  /**
   * used to create the imageInput from the imageProxy that is passed in
   * @param imageProxy The image to analyze
   */
  @Override
  public void analyze (@NonNull ImageProxy imageProxy)
  {
    Log.d ("Camera:", "In analyze");
    mediaImage = imageProxy.getImage ();
    if (mediaImage != null)
    {
      imageInput = InputImage.fromMediaImage (mediaImage,
          imageProxy.getImageInfo ().getRotationDegrees ());
      // Pass image to an ML Kit Vision API
      // ...

    }
  }

  /**
   * Sets up the colors for the image mask
   * @param byteBuffer the bytebuffer of the original image
   * @return the color used for the mask
   */
  @ColorInt
  private int[] maskColorsFromByteBuffer (ByteBuffer byteBuffer)
  {
    @ColorInt int[] colors = new int[maskWidth * maskHeight];
    for (int i = 0; i < maskWidth * maskHeight; i++)
    {
      float backgroundLikelihood = 1 - byteBuffer.getFloat ();
      if (backgroundLikelihood > 0.9)
      {
        colors[i] = Color.argb (255, 32, 32, 32);
      }
      else if (backgroundLikelihood > 0.2)
      {
        //Linear interpolation to make sure when backgroundLikelihood is 0.2,
        //the alpha is 0 and when backgroundLikelihood is 0.9, the alpha is 128.
        //+0.5 to round the float value to the nearest int.
        int alpha = (int) (182.9 * backgroundLikelihood - 36.6 + 0.5);
        colors[i] = Color.argb (255, 32, 32, 32);
      }
    }
    return colors;
  }

  /**
   * destroys the fragment so it is not running in the background
   */
  @Override
  public void onDestroyView ()
  {
    super.onDestroyView ();
  }

  /**
   * Could also be used for functionality of the fragment
   * @param view The View returned by {@link #onCreateView(LayoutInflater, ViewGroup, Bundle)}.
   * @param savedInstanceState If non-null, this fragment is being re-constructed
   * from a previous saved state as given here.
   */
  @Override
  public void onViewCreated (@NonNull View view,
      @Nullable Bundle savedInstanceState)
  {
    super.onViewCreated (view, savedInstanceState);
  }
}