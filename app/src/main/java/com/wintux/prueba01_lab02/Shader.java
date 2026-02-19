package com.wintux.prueba01_lab02;

import android.content.Context;
import android.content.res.Resources;
import android.opengl.GLES20;
import android.util.Log;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Shader {
    private static final boolean muestraLog = false;
    private static final String TAG = "Shader";

    /**
     * Crea un programa de shaders, compila los shaders, enlaza y los valida el
     * programa, retorna el ID del programa.
     */
    public static int creaPrograma(String codigoShaderDeVertice,
                                   String codigoShaderDeFragmento) {
        int programaID;
        /* Compila los shaders */
        int shaderDeVertice = compilaShader(GLES20.GL_VERTEX_SHADER,
                codigoShaderDeVertice);
        int shaderDeFragmento = compilaShader(GLES20.GL_FRAGMENT_SHADER,
                codigoShaderDeFragmento);
        /* Enlaza los shaders en un programa */
        programaID = enlazaPrograma(shaderDeVertice, shaderDeFragmento);
        if (muestraLog)
            validaElPrograma(programaID);
        return programaID;
    }
/**
 * Compila un shader, retorna el Id del objeto shader.
 */
private static int compilaShader(int tipoShader, String codigo) {
    /* Crea un objeto shader */
    final int shaderID = GLES20.glCreateShader(tipoShader);
    if (shaderID == 0) {
        if (muestraLog)
            Log.w(TAG, "No puede crear un nuevo shader.");
        return 0;
    }
    /* Vincula el objeto shader al código */
    GLES20.glShaderSource(shaderID, codigo);
    /* Compila el shader */
    GLES20.glCompileShader(shaderID);
    /* Obtiene el estado de la compilación del shader */
    final int[] estado = new int[1];
    GLES20.glGetShaderiv(shaderID, GLES20.GL_COMPILE_STATUS, estado, 0);
    if (muestraLog)
        /* Imprime la información LOG del shader a la salida LOG de Android */
        Log.v(TAG, "Resultado de la compilación:" + "\n" + codigo + "\n:"
                + GLES20.glGetShaderInfoLog(shaderID));
    /* Verifica el estado */
    if (estado[0] == 0) {
        /* Si existe error al compilar, se elimina el objeto shader */
        GLES20.glDeleteShader(shaderID);
        if (muestraLog)
            Log.w(TAG, "Error al compilar el shader.");
        return 0;
    }
    /* Retorna el ID del objeto shader */
    return shaderID;
}
/**
 * Crea el programa donde se enlaza los shaders.
 * Retorna el ID del objeto del programa o 0 si hay error en el enlace.
 */
public static int enlazaPrograma(int verticeID, int fragmentoID) {
    /* Crea un programa vacio */
    final int programa = GLES20.glCreateProgram();
    if (programa == 0) {
        if (muestraLog)
            Log.w(TAG, "No puede crear un nuevo programa");
        return 0;
    }
    /* Agrega el shader de vertice al programa */
    GLES20.glAttachShader(programa, verticeID);
    /* Agrega el shader de fragmento al programa */
    GLES20.glAttachShader(programa, fragmentoID);
    /* Se enlaza los dos shaders al programa */
    GLES20.glLinkProgram(programa);
    /* Retorna el estado del enlace */
    final int[] estado = new int[1];
    GLES20.glGetProgramiv(programa, GLES20.GL_LINK_STATUS, estado, 0);
    if (muestraLog)
        /* Imprime la información LOG del programa a la salida LOG de Android */
        Log.v(TAG, "Resultado del enlace del programa:\n"
                + GLES20.glGetProgramInfoLog(programa));
    /* Verifica el estado */
    if (estado[0] == 0) {
        /* Si existe error al enlazar, se elimina el objeto programa */
        GLES20.glDeleteProgram(programa);
        if (muestraLog)
            Log.w(TAG, "Error al enlazar el programa.");
        return 0;
    }
    /* Retorna el ID del objeto del programa */
    return programa;
}
    /**
     * Valida un programa del Opengl.
     */
    public static boolean validaElPrograma(int programaID) {
        GLES20.glValidateProgram(programaID);
        final int[] estado = new int[1];
        GLES20.glGetProgramiv(programaID, GLES20.GL_VALIDATE_STATUS, estado, 0);
        Log.v(TAG, "Resultado de la validación del programa: " + estado[0]
                + "\nLog:" + GLES20.glGetProgramInfoLog(programaID));
        return estado[0] != 0;
    }

    /**
     * Lee un archivo texto de recurso y retorna una cadena de todo texto.
     */
    public static String leeArchivoShader(Context contexto, int recursoID) {
        StringBuilder sb = new StringBuilder();
        try {
            InputStream file = contexto.getResources().openRawResource(
                    recursoID);
            InputStreamReader entrada = new InputStreamReader(file);
            BufferedReader bufferedReader = new BufferedReader(entrada);
            String linea;
            while ((linea = bufferedReader.readLine()) != null) {
                sb.append(linea + '\n');
            }
        } catch (IOException e) {
            throw new RuntimeException("No puede abrir archivo: " + recursoID, e);
        } catch (Resources.NotFoundException e) {
            throw new RuntimeException("Archivo no encontrado: " + recursoID, e);
        }
        return sb.toString();
    }
}
