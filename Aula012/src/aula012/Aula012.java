package aula012;

public class Aula012 {

    public static void main(String[] args) {
        Mamifero m = new Mamifero();
        Reptil r = new Reptil();
        Peixe p = new Peixe();
        Ave a = new Ave();
        
        Cachorro c = new Cachorro();
        c.emitirSom();
        c.locomover();
        
        Canguru k = new Canguru();
        k.emitirSom();
        k.locomover();
        
    }
    
}
