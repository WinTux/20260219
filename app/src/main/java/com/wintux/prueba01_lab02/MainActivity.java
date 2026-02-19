package com.wintux.prueba01_lab02;

import android.app.Activity;
import android.opengl.GLSurfaceView;
import android.os.Bundle;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        /* Se crea el objeto GLSurfaceView */
        GLSurfaceView superficie = new GLSurfaceView(this);
        /* Crea el contexto OpenGL ES 2.0 */
        superficie.setEGLContextClientVersion(2);
        /* Define el tamaño en bits del rojo, verde, azul, alfa, buffer de
         * profundidad y buffer de la plantilla (stencil). */
        superficie.setEGLConfigChooser(8, 8, 8, 8, 16, 8);
        /* Se crea el objeto Renderiza */
        Renderiza renderiza = new Renderiza(this);
        /* GLSurfaceView <- Renderiza : Inicia el renderizado */
        superficie.setRenderer(renderiza);
        /*
         * Activity <- GLSurfaceView : Coloca la Vista de la Superficie del
         * OpenGL como un Contexto de ésta Actividad.
         */
        setContentView(superficie);
        // setContentView(R.layout.activity_main);
    }
}
