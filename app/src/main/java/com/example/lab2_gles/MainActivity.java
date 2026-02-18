package com.example.lab2_gles;

import androidx.appcompat.app.AppCompatActivity;

import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {
    private GLSurfaceView gLView;
    private myWorkMode wmRef = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        gLView = new MyGLSurfaceView(this);
        setContentView(gLView);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, 1, 0, "Color Wheel");
        menu.add(0, 2, 0, "Color Wheel animation");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        setTitle(item.getTitle());

        switch (item.getItemId()) {

            case 1:
                myModeStart(new myColorWheelMode(),
                        GLSurfaceView.RENDERMODE_WHEN_DIRTY);
                return true;

            case 2:
                myModeStart(new myColorWheelAnimationMode(),
                        GLSurfaceView.RENDERMODE_CONTINUOUSLY);
                return true;
        }

        return super.onOptionsItemSelected(item);
    }

    public void myModeStart(final myWorkMode wmode, int rendermode) {
        gLView.setRenderMode(rendermode);
        gLView.queueEvent(new Runnable() {
            @Override
            public void run() {
                wmode.myCreateShaderProgram();
                ((MyGLSurfaceView)gLView).getRenderer().currentMode = wmode;
            }
        });
        gLView.requestRender();
    }
}