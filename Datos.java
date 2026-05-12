import java.util.Scanner; //es una herramienta que sirve para leer lo que uno escribe en el teclado 

public class Datos{
// clase nombrada Datos 
  public static void main (String args[]){
//esto se necesita para decirle al programa desde donde tiene que empezar a leer el codigo 

   Scanner scanner = new Scanner (System.in);
//es la herramienta que usaremos y volvemos a darle nombre a la clase para transformala en variable en mi caso la volvi 
//a nombrar scanner y new scanner System para darle decirle que reciba lo que nosotros escribimos en el teclado 

   System.out.println("ingrese el nombre");
// aqui imprime lo que se tiene que ingresar
   String nombre = scanner.nextLine();
// toma lo escrito del texto para guardarlo
//se uso el nextline para texto 
   System.out.println("ingrese la edad");
//de igual manera impreme para uno ingresar la edad 
   int edad = scanner.nextInt();
// int para numero , nextInt para que tome el valor escrito a numero 
   System.out.println("bienvenido ,"+ nombre);
   // imprimimos un texto dando la bienvenida y concatenamos el nombre que escribimos anteriormente aqui
   if(edad>=18){
//ya empezamos con las condiciones si es mayor a tal numero debe imprimir el siguiente texto 
   System.out.println ("eres mayor de edad");
  }
   else{
// y en dado caso que no sea mayor se imprime el siguiente texto
   System.out.println ("eres menor de edad");
  }
 scanner.close();
//cerramos el scanner
 }
}