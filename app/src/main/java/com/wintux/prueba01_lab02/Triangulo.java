package com.wintux.prueba01_lab02;

import android.content.Context;
import android.opengl.GLES20;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

public class Triangulo {
    /* ID del programa generado */
    private int programaID;
    /* Almacenan las ubicaciones de las variables atributos */
    private int aVertices;
    private int aColores;
    /* Almacenan las ubicaciones de las variables uniformes */
    private int uMatrizProyeccionVistaModelo;
    /**
     *      2
     *     /\
     *    /  \
     *   /    \
     *  /      \
     * /________\
     * 0         1
     */
    private float vertices[] = new float[] {
            -3, -3, // 0
            3, -3, // 1
            0, 3, // 2
    };
    byte maxColor = (byte)255;
    private byte colores[] = new byte[] {
            maxColor, 0, 0, 1, // 0
            maxColor, 0, 0, 1, // 1
            maxColor, 0, 0, 1 // 2
    };
    private FloatBuffer bufVertices;
    private ByteBuffer bufColores;
    public Triangulo(Context contexto) {
        /* Lee los vértices */
        ByteBuffer bufByte = ByteBuffer.allocateDirect(vertices.length * 4);
        bufByte.order(ByteOrder.nativeOrder()); // Utiliza el orden de byte nativo
        bufVertices = bufByte.asFloatBuffer(); // Convierte de byte a float
        bufVertices.put(vertices);
        bufVertices.rewind(); // puntero al principio del buffer
        /* Lee los colores */
        bufColores = ByteBuffer.allocateDirect(colores.length);
        bufColores.put(colores);
        bufColores.position(0); // puntero al principio del buffer
        /* Se leen los shaders */
        String codigoVertice = Shader
                .leeArchivoShader(contexto, R.raw.shader_vertice);
        String codigoFragmento = Shader
                .leeArchivoShader(contexto, R.raw.shader_fragmento);
        /* Crea el programa */
        programaID = Shader.creaPrograma(codigoVertice, codigoFragmento);
        /* Obtiene las ubicaciones de la variables atributos */
        aColores = GLES20.glGetAttribLocation(programaID, "aColores");
        aVertices = GLES20.glGetAttribLocation(programaID, "aVertices");
        /* Obtiene la ubicación de la variable uniforme */
        uMatrizProyeccionVistaModelo = GLES20.glGetUniformLocation(programaID,
                "uMatrizProyeccionVistaModelo");
    }
    public void dibuja(float[] MatrizProyeccionVistaModelo) {
        /* Instala el programa para utilizarlo */
        GLES20.glUseProgram(programaID);
        /* Se especifica los datos de la matriz de Proyección-Vista-Modelo */
        GLES20.glUniformMatrix4fv(uMatrizProyeccionVistaModelo, 1, false,
                MatrizProyeccionVistaModelo, 0);
        /* Se especifica los datos del arreglo de vértices */
        GLES20.glVertexAttribPointer(aVertices, 2, GLES20.GL_FLOAT, false, 0,
                bufVertices);
        /* Se activa el arreglo de vértices */
        GLES20.glEnableVertexAttribArray(aVertices);
        /* Se especifica los datos del arreglo de colores */
        GLES20.glVertexAttribPointer(aColores, 4, GLES20.GL_UNSIGNED_BYTE, false,
                0, bufColores);
        /* Se activa el arreglo de colores */
        GLES20.glEnableVertexAttribArray(aColores);
        /* Renderiza las primitivas desde los datos de los arreglos (vertices, colores) */
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 3);
        /* Se deshabilita el acceso a los arreglos */
        GLES20.glDisableVertexAttribArray(aVertices);
        GLES20.glDisableVertexAttribArray(aColores);
    }

}
