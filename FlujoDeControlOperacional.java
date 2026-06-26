import java.util.Scanner;

 public class FlujoDeControlOperacional{
  
  public static void main(String args[]){
    
    Scanner scan = new Scanner(System.in);
    
  double montoTotalRecaudado = 0.0;
  int guiasDespachadasConExito = 0;
  int solicitudesNegadas = 0;
  String opcionContinuar = "";;
  String opcionPregunta = "";
  
  System.out.println("---- Bienvenido al Sistema De Eco-Logística Caribe Express ----\n");
  
  do{
    
    String nombreCompleto = "";
    String cedula = "";
    boolean isEstudianteUCR;
    
    double peso = 0.0;
    double largo = 0.0;
    double ancho = 0.0;
    double alto = 0.0;
    
    String codigoRastreo = "";
    String ciudadDestino = "";
    boolean esFragil;
    
    double costoBase = 0.0;
    double recargo = 0.0;
    double subTotal = 0.0;
    double descuento = 0.0;
    double totalPagar = 0.0;
    
    System.out.println("---- Ingrese los datos del cliente ----\n");
    
    System.out.println("Nombre Completo");
    nombreCompleto = scan.nextLine();
    
    System.out.println("Ingrese la cedula");
    cedula = scan.nextLine();
    
    System.out.println("¿Es estudiante UCR?" + " S/N");
    isEstudianteUCR = scan.nextLine().equalsIgnoreCase("S");
    
    System.out.println("---- Ingrese los datos del paquete ----\n");
    
    System.out.println("Ingrese el peso del paquete" + " (KG)");
    peso = scan.nextDouble();
    
    System.out.println("Ingrese lo largo que es paquete" + " (CM)");
    largo = scan.nextDouble();
    
    System.out.println("Ingrese la anchura del paquete" + " (CM)");
    ancho = scan.nextDouble();
    
    System.out.println("Ingrese la altura del paquete" + " (CM)");
    alto = scan.nextDouble();
    
    scan.nextLine();
    
    System.out.println("---- Ingrese los datos del envio ----\n");
      
    System.out.println("Ingrese el codigo de rastreo");
    codigoRastreo = scan.nextLine();
    
    System.out.println("Ingrese la ciudad del destino");
    ciudadDestino = scan.nextLine();
    
    System.out.println("¿El paquete es fragil?" + " (S/N)");
    esFragil = scan.nextLine().equalsIgnoreCase("S");
    
    
    
    Cliente cliente = new Cliente(nombreCompleto, cedula, isEstudianteUCR);
    Envio envio = new Envio(codigoRastreo, ciudadDestino, esFragil, cliente, peso, largo, ancho, alto);
    
    if(envio.validarPeso(peso)){
      
      System.out.println(envio.toString());
    
      costoBase = envio.calcularCostoBase(peso);
      recargo = envio.aplicarRecargos(costoBase);
      subTotal = costoBase + recargo;
      descuento = envio.aplicarDescuentoUCR(subTotal);
      totalPagar = subTotal - descuento;
      
      montoTotalRecaudado += totalPagar;
      guiasDespachadasConExito ++;
      
    }else{
      
      System.out.println("ERROR, EL PAQUETE SOBREPASO EL LIMITE DE PESO, VUELVA A INTENTAR");
      solicitudesNegadas ++;
      
    }
      
   System.out.println("¿Desea resgistrar otro envio?" + " (S/N)");
   opcionContinuar = scan.nextLine();

    
  }while (!opcionContinuar.equalsIgnoreCase("N"));
  
  System.out.println("==== INFORME DE CIERRE ====\n");
    
  System.out.println("==== Monto financiero total neto recolectado ====");
  System.out.println(montoTotalRecaudado);
  
  System.out.println("==== Guías despachadas con éxito ====");
  System.out.println(guiasDespachadasConExito);
  
  System.out.println("==== Solicitudes denegadas por sobrepeso ====");
  System.out.println(solicitudesNegadas);
  
  
  
  }//llave main
  
}// llave class