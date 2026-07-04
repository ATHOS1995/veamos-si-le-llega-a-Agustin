//este es un ejercicio donde se me repite el promedio 7 veces y no encuentro el error.


import  java.util.Scanner;

public class promediosdetemperaturasyotros {
    public static void main (String[]args){
         Scanner teclado = new Scanner(System.in);

    double suma=0;
      double [] temperaturas= new double[7];
       

       for(int i=0;i<temperaturas.length;i++){
        
 System.out.println("ingresa una temperatura; ");
   

       
    temperaturas[0] = teclado.nextInt();  


    
           suma=suma + temperaturas[0];
           System.out.println(suma);
       }



 for(int i=0; i<temperaturas.length;i++){
    double promedio=0;
  promedio=   suma/(double)temperaturas.length;

System.out.println("el promedio de temeraturas es : " + promedio);
    }
 


       }

    }