package aula014;

public class Aula014 {

    public static void main(String[] args) {
        Video[] v = new Video[3];
        
        v[0] = new Video("Aula 01 de POO");
        v[1] = new Video("Aula 02 de Python");
        v[2] = new Video("Aula 03 de Android");
        
        Gafanhoto g1 = new Gafanhoto("Jubileu",22,"M","Juba");
        Gafanhoto g2 = new Gafanhoto("Cleuza",12,"F","Cle");
        
        Visualizacao view1 = new Visualizacao(g1, v[0]);
        view1.avaliar();
        Visualizacao view2 = new Visualizacao(g1, v[1]);
        view2.avaliar(35f);
        
        System.out.println(v[0].toString());
        
        System.out.println(g1.toString());
        System.out.println(g2.toString());
        
        System.out.println(view1);
        System.out.println(view2);
        
        
    }
    
}
