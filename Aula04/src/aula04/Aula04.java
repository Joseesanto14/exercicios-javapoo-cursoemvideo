 
package aula04;

 
public class Aula04 {

    
    public static void main(String[] args) {
         Caneta c1 = new Caneta();
         Caneta canetaDoJose = new Caneta();
         
         c1.Caneta("c1", 0.5f, "Bic Cristal");
         c1.status();
         
         canetaDoJose.Caneta("Caneta do José",2.0f,"Bic Preta");
         canetaDoJose.setTampada(false);
         canetaDoJose.status();
    }
    
}