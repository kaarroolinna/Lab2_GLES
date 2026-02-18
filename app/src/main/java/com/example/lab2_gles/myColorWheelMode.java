package com.example.lab2_gles;

import android.opengl.GLES32;

public class myColorWheelMode extends myWorkMode {

    myColorWheelMode() {
        super();
        myCreateScene();
    }

    @Override
    protected void myCreateScene() {

        arrayVertex = new float[] {
                0f, 0f, 0f,      1f, 1f, 1f,
                -0.23863606f,  0.49553288f, 0f,    1f, 0f, 1f,
                -0.53621036f,  0.12238652f, 0f,    1f, 0f, 0f,
                -0.43000732f, -0.34291940f, 0f,    1f, 0.5f, 0f,
                0.0f,        -0.55f,       0f,    1f, 1f, 0f,
                0.43000732f, -0.34291940f, 0f,    0f, 1f, 0f,
                0.53621036f,  0.12238652f, 0f,    0f, 1f, 1f,
                0.23863606f,  0.49553288f, 0f,    0f, 0f, 1f,
                -0.23863606f,  0.49553288f, 0f,    1f, 0f, 1f,


                -0.9f, -0.65f, 0f,   1f, 0f, 0f,
                -0.9f, -0.90f, 0f,   1f, 0f, 0f,

                -0.6f, -0.65f, 0f,   1f, 0.5f, 0f,
                -0.6f, -0.90f, 0f,   1f, 0.5f, 0f,

                -0.3f, -0.65f, 0f,   1f, 1f, 0f,
                -0.3f, -0.90f, 0f,   1f, 1f, 0f,

                0.0f, -0.65f, 0f,   0f, 1f, 0f,
                0.0f, -0.90f, 0f,   0f, 1f, 0f,

                0.3f, -0.65f, 0f,   0f, 1f, 1f,
                0.3f, -0.90f, 0f,   0f, 1f, 1f,

                0.6f, -0.65f, 0f,   0f, 0f, 1f,
                0.6f, -0.90f, 0f,   0f, 0f, 1f,

                0.9f, -0.65f, 0f,   1f, 0f, 1f,
                0.9f, -0.90f, 0f,   1f, 0f, 1f,
        };

        numVertex = 23;
    }



    @Override
    public void myCreateShaderProgram() {
        myCompileAndAttachShaders(
                myShadersLibrary.vertexShaderCode2,
                myShadersLibrary.fragmentShaderCodeLight);

        myVertexArrayBind2(arrayVertex,6,
                "vPosition",0,
                "vColor",3*4);
    }

    @Override
    public void myUseProgramForDrawing(int width, int height) {
        GLES32.glUseProgram(gl_Program);
        GLES32.glBindVertexArray(VAO_id);

        int lightHandle = GLES32.glGetUniformLocation(gl_Program, "vLight");

        GLES32.glUniform1f(lightHandle, 1.0f);
        GLES32.glDrawArrays(GLES32.GL_TRIANGLE_FAN, 0, 9);
        GLES32.glDrawArrays(GLES32.GL_TRIANGLE_STRIP, 9, 14);
        GLES32.glBindVertexArray(0);

    }
}
