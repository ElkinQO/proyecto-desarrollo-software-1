public class Envio{
  
  private String codigoRastreo;
  private String ciudadDestino;
  private boolean esFragil;
  private Cliente cliente;
  private Dimensiones dimensiones;
  
  public Envio(String codigoRastreo , String ciudadDestino , boolean esFragil, Cliente cliente , double peso, double largo, double ancho, double alto){
    
    this.codigoRastreo = codigoRastreo;
    this.ciudadDestino = ciudadDestino;
    this.esFragil = esFragil;
    this.cliente = cliente;
    this.dimensiones = new Dimensiones (peso , largo , ancho , alto);
    
  } 
  
  public void setCodigoRastreo(String codigoRastreo) {
    this.codigoRastreo = codigoRastreo;
  }
  
  public String getCodigoRastreo() {
    return codigoRastreo;
  }
  
  
  public void setCiudadDestino(String ciudadDestino) {
    this.ciudadDestino = ciudadDestino;
  }
  
  public String getCiudadDestino() {
    return ciudadDestino;
  }
  
  
  public void setEsFragil(boolean esFragil) {
    this.esFragil = esFragil;
  }
  
  public boolean getEsFragil() {
    return esFragil;
  }
  
  public boolean validarPeso(double peso){
    
    if(peso > 50){
      
      return false;
      
    }else{
      
      return true;
    }
  }
  
  public double calcularCostoBase(double peso){
    
    double costoBase = 2500;
    
    if(peso <= 5){
      
      return costoBase;
      
    }else{
      
      double pesoReducido = (peso - 5);
      return costoBase + (pesoReducido * 500);
      
    }
    
  }
  
  public double aplicarRecargos(double costoBase){
    
    if(esFragil){
      
      return costoBase * 0.15;
      
    }else{
      
      return 0.00;
      
    }
    
    
  }
  
 public double aplicarDescuentoUCR(double subtotal) {

    if(this.cliente.getIsEstudianteUCR()) {
        
        double descuento = subtotal * 0.10;
        return descuento;
        
    } else {
        return 0.00;
    }
      
     
    }
 
 
@Override
  public String toString(){
    String esEstudiante="";
    String nombreCompleto = this.cliente.getNombreCompleto();
      
    double costoBase = this.calcularCostoBase(this.dimensiones.getPeso());
    double recargo = this.aplicarRecargos(costoBase);
    double subtotal = costoBase + recargo;
    double descuento = this.aplicarDescuentoUCR(subtotal);
    double total = subtotal - descuento;
    
    if (cliente.getIsEstudianteUCR()){
      
      esEstudiante = "(Estudiante UCR)";
    }else{
      
      esEstudiante ="";
    }
    String fragil ="";
    if(esFragil == true){
      
      fragil= "SÍ";
      
    }else{
      fragil= "NO";
      
    }
    return (
      String.format("==========================================%n")
    + String.format("    CARIBE EXPRESS - COMPROBANTE%n")
    + String.format("==========================================%n")
    + String.format("Codigo: %s | Destino: %s%n", 
        this.codigoRastreo, this.ciudadDestino)

    + String.format("Remitente: %s %s%n" , nombreCompleto, esEstudiante) 
              
    + String.format("------------------------------------------%n")     
              
    + String.format("PAQUETE: %.1fkg | %.1fx %.1fx %.1fcm | Frágil: %s%n", 
        this.dimensiones.getPeso(),
        this.dimensiones.getLargo(),
        this.dimensiones.getAncho(),
        this.dimensiones.getAlto(),
        fragil)

    + String.format("------------------------------------------%n")

    + String.format(
        "Costo Base: ¢%.2f%nManejo Frágil: ¢%.2f%nDescuento UCR: ¢%.2f%n",
        costoBase,
        recargo,
        descuento
    )

    +  String.format( "------------------------------------------%n")
    + String.format("TOTAL A PAGAR: ¢%.2f%n", total)
    +  String.format( "==========================================%n")
);
    
    
  }
    
  
  
  
}