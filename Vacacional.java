import java.util.Scanner;

public class Vacacional{
 public static void main(String args[]){

  Scanner entrada = new Scanner(System.in);
  String nombre = "";
  int clave = 0 , antiguedad = 0 ;

  System.out.println ("................................");
  System.out.println ("bienvenido al sistema de vacaciones");
  System.out.println ("................................");
  System.out.println ("");

  System.out.println ("nombre del trabajador");
  nombre = entrada.nextLine();
  
  System.out.println ("cuanto tiempo tienen el trabajador en la empresa");
  antiguedad = entrada.nextInt();

System.out.println ("cual es la clave del trabajador ");
clave = entrada.nextInt();

if(clave == 1){
 if (antiguedad == 1){
System.out.println ("el trabajador " + nombre + "tiene derecho a 6 dias de vaciones" );
} else if (antiguedad >= 2 && antiguedad <= 6){
System.out.println ("el trabajador " + nombre + "tiene derecho a 14 dias de vaciones" );
 } else if (antiguedad >= 7){
System.out.println ("el trabajador " + nombre + "tiene derecho a  20 dias de vaciones" );
}
  } else if (clave == 2){
if (antiguedad == 1){
System.out.println ("el trabajador " + nombre + "tiene derecho a 7 dias de vaciones" );
} else if (antiguedad >= 2 && antiguedad <= 6){
System.out.println ("el trabajador " + nombre + "tiene derecho a 15 dias de vaciones" );
 } else if (antiguedad >= 7){
System.out.println ("el trabajador " + nombre + "tiene derecho a  22 dias de vaciones" );
}
  } else if (clave == 3){
if (antiguedad == 1){
System.out.println ("el trabajador " + nombre + "tiene derecho a 10 dias de vaciones" );
} else if (antiguedad >= 2 && antiguedad <= 6){
System.out.println ("el trabajador " + nombre + "tiene derecho a 20 dias de vaciones" );
 } else if (antiguedad >= 7){
System.out.println ("el trabajador " + nombre + "tiene derecho a  30 dias de vaciones" );
}
  } else {
    System.out.println ("error la clave es incorrecta ");
  }
 }
}