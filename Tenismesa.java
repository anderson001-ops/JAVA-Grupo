import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;


public class Tenismesa{
 public static void main(String args[]){

  Scanner scanneruno = new Scanner (System.in);

  System.out.println("ingresa tu nombre");
  String nombre =scanneruno.nextLine();
  
  System.out.println("bienvenido a nuestra tienda de tenis de mesa " + nombre);

  Map<String,Integer> raquetas = new HashMap<>();
  raquetas.put("DHS",100000);
  raquetas.put("BUTTERFLY",300000);
  raquetas.put("STIGA",100000);
  raquetas.put("JOOLA",150000);
  raquetas.put("DONIC",150000);

  Scanner scannerdos = new Scanner (System.in);

  System.out.println("que marca te interesa?");
  String marca =scannerdos.nextLine();

  if(raquetas.containsKey(marca)){
  int precio = raquetas.get(marca);
  System.out.println("la raqueta "+ marca + " cuesta " + precio + nombre );
  }
  else {
   System.out.println ("no se encontro la marca o no existe tal producto " + nombre);
  }
 }
}