uniform mat4 uMatrizProyeccionVistaModelo;
attribute vec4 aColores;
attribute vec2 aVertices;
varying vec4 pColores;
void main() {
    // Envia el color al shader de fragmento.
    pColores = aColores;
    gl_Position = uMatrizProyeccionVistaModelo * vec4(aVertices, 0.0, 1.0);
}