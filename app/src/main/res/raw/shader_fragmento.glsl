precision mediump float;
// Estas variables son enviadas del shader de vértice.
varying vec4 pColores;
void main() {
    // La salida gl_FragColor es un vec4 que contiene el pixel color de este fragmento
    gl_FragColor = pColores;
}
