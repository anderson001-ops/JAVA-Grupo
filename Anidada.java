import java.util.Scanner;

public class Anidada{
 public static void main(String args[]){
  
  Scanner scanner = new Scanner (System.in);

  System.out.println("hola bienvenido a la calculadora selecciona una de las siguientes opciones , 1 suma , 2 resta , 3 multiplicacion , 4 division ");
  int operacion = scanner.nextInt();

  System.out.println("ingresa el primer numero ");
  int num_uno = scanner.nextInt();

  System.out.println("ingresa el primer numero ");
  int num_dos = scanner.nextInt();
  
  int resultado = 0;
  
  if(operacion == 1){
   resultado = num_uno + num_dos;
    System.out.println("el resultado de la suma es " + resultado);
  } else if (operacion == 2){
       resultado = num_uno - num_dos;
    System.out.println("el resultado de la resta es " + resultado);
  } else if (operacion == 3){
       resultado = num_uno * num_dos;
    System.out.println("el resultado de la multiplicacion es " + resultado);
  } else if (operacion == 4){
       resultado = num_uno / num_dos;
    System.out.println("el resultado de la division es " + resultado);
  } else {
    System.out.println ("la opción que eligiste no existe");
  }
 }
}