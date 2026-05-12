public class Ciclostres{
public static void main (String args[]){

  int i = 0;
  System.out.println("serie con for");
  for(i = 1 ; i <= 10 ; i++){
  if (i < 10){
  System.out.println(i + ",");
   } else {
   System.out.println (i);
   }
  }
 i = 1;
System.out.println ("");

  System.out.println("serie con while");
  while(i <= 10){
  if (i < 10){
  System.out.println(i + ",");
   } else {
   System.out.println (i);
   }
  i++;
  }
i= 1 ;
System.out.println ("");

System.out.println("serie con do while");
do{
  if (i < 10){
  System.out.println(i + ",");
   } else {
   System.out.println (i);
   }
  i++;
  }while (i <= 10);
 }
}