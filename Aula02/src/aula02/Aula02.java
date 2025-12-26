/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula02;

public class Aula02 {

    public static void gerarCanetas(){
        Caneta c1 = new Caneta();
        c1.cor = "azul" ;
        c1.ponta = (float) 0.5;
        c1.carga = 100;
        c1.tampada = true;
        
        c1.status();
        c1.rabiscar();
        c1.destampar();
        c1.rabiscar();
        
        Caneta c2 = new Caneta();
        c2.cor = "preta";
        c2.ponta= (float) 2.0;
        c2.carga = 80;
        c2.tampada = false;
        
        c2.rabiscar();
        System.out.println(c2.toString());
    }    
    
    public static void gerarMarcaTexto(){
        MarcaTexto candy = new MarcaTexto();
        candy.carga = 90;
        candy.cheiro = "doce";
        candy.corTinta = "rosa/vermelho";
        candy.estado = "usado";
        candy.formato = "cilindrico";
        candy.tamanhoPonta = 0.7;
        candy.tampado = true;
        candy.validade = "indefinida";
        
        candy.destampar();
        candy.destacar("Titulo");
        candy.tampar();
        System.out.println(candy.carga);
    }
    
    public static void main(String[] args) {
        Treino A01 = new Treino();
        
        A01.iniciarTreino(30.0, 2.0, "Calistenia", "Pedro", "facil", args, args, args);
        A01.fazerExercicio("prancha", 1.0);
        A01.chamarInstrutor();
        A01.setInstrutor("João Kartloz");
        A01.chamarInstrutor();
    }
   
    
}
