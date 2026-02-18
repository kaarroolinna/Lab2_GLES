package com.example.lab2_gles;

import android.opengl.GLES32;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

public class myWorkMode {

    protected float[] arrayVertex;
    protected int numVertex;
    protected int gl_Program;
    protected int VAO_id;
    protected int VBO_id;

    public myWorkMode() { }

    protected int myCompileShader(int type, String shaderCode) {
        int shader = GLES32.glCreateShader(type);
        GLES32.glShaderSource(shader, shaderCode);
        GLES32.glCompileShader(shader);
        return shader;
    }

    protected void myCompileAndAttachShaders(String vertexCode, String fragmentCode) {

        int vertexShader = myCompileShader(GLES32.GL_VERTEX_SHADER, vertexCode);
        int fragmentShader = myCompileShader(GLES32.GL_FRAGMENT_SHADER, fragmentCode);

        gl_Program = GLES32.glCreateProgram();
        GLES32.glAttachShader(gl_Program, vertexShader);
        GLES32.glAttachShader(gl_Program, fragmentShader);
        GLES32.glLinkProgram(gl_Program);

        GLES32.glUseProgram(gl_Program);
    }

    protected void getId_VAO_VBO() {
        int[] vao = new int[1];
        int[] vbo = new int[1];

        GLES32.glGenVertexArrays(1, vao, 0);
        GLES32.glGenBuffers(1, vbo, 0);

        VAO_id = vao[0];
        VBO_id = vbo[0];
    }

    protected void myVertexArrayBind2(float[] src, int stride,
                                      String atrib1, int offset1,
                                      String atrib2, int offset2) {

        ByteBuffer bb = ByteBuffer.allocateDirect(src.length * 4);
        bb.order(ByteOrder.nativeOrder());
        FloatBuffer buffer = bb.asFloatBuffer();
        buffer.put(src);
        buffer.position(0);

        getId_VAO_VBO();

        GLES32.glBindVertexArray(VAO_id);

        GLES32.glBindBuffer(GLES32.GL_ARRAY_BUFFER, VBO_id);
        GLES32.glBufferData(GLES32.GL_ARRAY_BUFFER,
                src.length * 4, buffer, GLES32.GL_STATIC_DRAW);

        int handle = GLES32.glGetAttribLocation(gl_Program, atrib1);
        GLES32.glEnableVertexAttribArray(handle);
        GLES32.glVertexAttribPointer(handle,
                3, GLES32.GL_FLOAT, false,
                stride * 4, offset1);

        handle = GLES32.glGetAttribLocation(gl_Program, atrib2);
        GLES32.glEnableVertexAttribArray(handle);
        GLES32.glVertexAttribPointer(handle,
                3, GLES32.GL_FLOAT, false,
                stride * 4, offset2);

        GLES32.glBindBuffer(GLES32.GL_ARRAY_BUFFER, 0);
        GLES32.glBindVertexArray(0);
    }

    public void myCreateShaderProgram() { }

    protected void myCreateScene() { }

    public void myUseProgramForDrawing(int width, int height) {
        GLES32.glBindVertexArray(VAO_id);
        GLES32.glDrawArrays(GLES32.GL_TRIANGLES, 0, numVertex);
        GLES32.glBindVertexArray(0);
    }
}
