package com.wintux.prueba01_lab02;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class Renderiza implements GLSurfaceView.Renderer {
    /* Objeto */
    private Triangulo triangulo;
    /* Matrices */
    private final float[] MatrizVista = new float[16];
    private final float[] MatrizProyeccion = new float[16];
    private final float[] MatrizProyeccionVistaModelo = new float[16];
    /* Contexto */
    private Context contexto;
    public Renderiza(Context contexto) {
        this.contexto = contexto;
    }
    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig arg1) {
        triangulo = new Triangulo(contexto);
        /* Color de fondo */
        GLES20.glClearColor(0, 1, 1, 1);
    }
    @Override
    public void onDrawFrame(GL10 gl) {
        /* Inicializa el buffer de color */
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        triangulo.dibuja(MatrizProyeccionVistaModelo);
    }
    @Override
    public void onSurfaceChanged(GL10 gl, int width, int height) {
        /* Ventana de despliegue */
        GLES20.glViewport(0, 0, width, height);
        /* Proyección paralela */
        Matrix.orthoM(MatrizProyeccion, 0, -4, 4, -6, 6, -5, 5);
        /* Matriz de la Cámara */
        Matrix.setLookAtM(MatrizVista, 0, 0, 0, 0, 0, 0, -1, 0, 1, 0);
        /* Matriz de Proyección * Modelo-Vista */
        Matrix.multiplyMM(MatrizProyeccionVistaModelo, 0, MatrizProyeccion, 0,
                MatrizVista, 0);
    }
}
