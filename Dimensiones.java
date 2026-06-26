public class Dimensiones {
  private double peso;
  private double largo;
  private double ancho;
  private double alto;
  
  public Dimensiones(double peso, double largo, double ancho, double alto){
    this.peso = peso;
    this.largo = largo;
    this.ancho = ancho;
    this.alto = alto;
  
}

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getPeso() {
        return peso;
    }

   
    public void setLargo(double largo) {
        this.largo = largo;
    }

    public double getLargo() {
        return largo;
    }

   
    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    public double getAncho() {
        return ancho;
    }

  
    public void setAlto(double alto) {
        this.alto = alto;
    }

    public double getAlto() {
        return alto;
    }
}

