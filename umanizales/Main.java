package co.edu.umanizales;

class Olga {
     public void ensenar() {
         System.out.println("Olga enseña");
     }

     public void cocinar() {
         System.out.println("Olga cocina");
     }
 }

class Silvana extends Olga {
     @Override
     public void cocinar() {
         System.out.println("Silvana cocina agua helada");
     }

     public void agua() {
         System.out.println("Silvana hace agua hervida");
     }
 }

 public class Main {
     public static void main(String[] args) {
         Olga silvana = new Silvana(); // Silvana disfrazada de Olga
         silvana.cocinar(); // Polimorfismo

         // Quitarle el disfraz:
         Silvana verdaderaSilvana = (Silvana) silvana;
         verdaderaSilvana.agua();
         verdaderaSilvana.ensenar();
     }
 }
