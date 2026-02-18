package com.example.lab2_gles;

import android.os.SystemClock;
import android.opengl.GLES32;

public class myColorWheelAnimationMode extends myColorWheelMode {

    @Override
    public void myUseProgramForDrawing(int width, int height) {
        GLES32.glUseProgram(gl_Program);
        GLES32.glBindVertexArray(VAO_id);

        long time = SystemClock.uptimeMillis() % 2000L;
        float light = (time <= 1000) ? time : (2000 - time);
        float intensity = 0.2f + 0.8f * (light / 1000.0f);
        int lightHandle = GLES32.glGetUniformLocation(gl_Program, "vLight");

        GLES32.glUniform1f(lightHandle, 1.0f);
        GLES32.glDrawArrays(GLES32.GL_TRIANGLE_FAN, 0, 9);

        GLES32.glUniform1f(lightHandle, intensity);
        GLES32.glDrawArrays(GLES32.GL_TRIANGLE_STRIP, 9, 14);

        GLES32.glBindVertexArray(0);
    }

}

