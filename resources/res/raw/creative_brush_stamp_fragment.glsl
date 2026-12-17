precision highp float;

uniform sampler2D u_tipTexture;
uniform vec4 u_color;

varying vec2 v_texCoord;
varying vec4 v_stampParams;

void main() {
  vec4 tipColor = texture2D(u_tipTexture, v_texCoord);
  
  float tipIntensity = tipColor.r;
  
  float pressureAlpha = v_stampParams.x;
  
  float finalAlpha = tipIntensity * pressureAlpha;
  
  gl_FragColor = vec4(u_color.rgb * finalAlpha, finalAlpha);
}
