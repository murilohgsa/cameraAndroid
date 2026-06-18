package com.example.myapplication5;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.common.util.concurrent.ListenableFuture;

import java.util.concurrent.ExecutionException;

public class MainActivity extends AppCompatActivity {
    ListenableFuture<ProcessCameraProvider> cameraProviderFuture;
    PreviewView previewView;
    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        previewView=findViewById(R.id.previewView);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        if (checkAndRequestPermission()){
            cameraProviderFuture = ProcessCameraProvider.getInstance(this);
            cameraProviderFuture.addListener(() -> {
                try {
                    ProcessCameraProvider cameraProvider = cameraProviderFuture.get();
                    bindPreview(cameraProvider);

                }catch (ExecutionException | InterruptedException e){

                }
            }, ContextCompat.getMainExecutor(this));

        }
        button.setOnClickListener(v -> {
            trocaCamera();
            ProcessCameraProvider cameraProvider = null;
        });

    }
    private void bindPreview(ProcessCameraProvider cameraProvider){
        androidx.camera.core.Preview preview = new Preview.Builder().build();
        cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA;
        preview.setSurfaceProvider(previewView.getSurfaceProvider());
        cameraProvider.bindToLifecycle(this, cameraSelector, preview);
    }

    public CameraSelector trocaCamera(CameraSelector cameraSelector){
        if(cameraSelector.equals(CameraSelector.DEFAULT_BACK_CAMERA)){
            return CameraSelector.DEFAULT_FRONT_CAMERA;
        }else {
            return CameraSelector.DEFAULT_BACK_CAMERA;
        }
    }
    public boolean checkAndRequestPermission(){
        if(ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED){
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, 100);
        }
        return true;
    }
}