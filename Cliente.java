public class Cliente {
  
  private String nombreCompleto;
  private String cedula;
  private boolean isEstudianteUCR;
  
  
  public Cliente(String nombreCompleto, String cedula, boolean isEstudianteUCR){
    this.nombreCompleto = nombreCompleto;
    this.cedula = cedula;
    this.isEstudianteUCR = isEstudianteUCR;
  }
  
  public void setNombreCompleto(String nombreCompleto){
    this.nombreCompleto = nombreCompleto;
  }
  
  public String getNombreCompleto(){
    return nombreCompleto;
  }
  
  public void setCedula(String cedula){
        this.cedula = cedula;
  }
  
  public String getCedula(){
    return cedula;
  }
  
  public void setIsEstudianteUCR(boolean isEstudianteUCR){
    this.isEstudianteUCR = isEstudianteUCR;
  }
  
  public boolean getIsEstudianteUCR(){
    return isEstudianteUCR;
  }
  
}
  
  