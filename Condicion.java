public class Condicion{
  public static void main (String args[]){
    
   int matematicas = 5;
   int biologia = 5;
   int quimica = 5;
   int resultado = 0;

   resultado=(matematicas+biologia+quimica) / 3;
   
   if(resultado >=6){
    System.out.println("el alumno aprobo" + resultado);
  } else{
    System.out.println("el alumno reprobo" + resultado);
  }
 }
}