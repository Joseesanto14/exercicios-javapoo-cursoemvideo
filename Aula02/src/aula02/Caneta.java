/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula02;

public class Caneta {
    String cor;
    float ponta;
    int carga;
    boolean tampada;
    
    void rabiscar(){
        if (this.tampada){
            System.out.println("Erro, não posso rabiscar, estou tampada!");
        }else{
            System.out.println("Estou rabiscando!");
        }
    }
    
    void tampar(){
        this.tampada = true;
    }
    
    void destampar(){
        this.tampada = false;
    }
    
    void status(){
        System.out.println("A caneta eh da cor: " + this.cor);
        System.out.println("Tamanho da ponta: " + this.ponta);
        System.out.println("Porcentagem da carga: " + this.carga + "%");
        System.out.println("Tampada: " + this.tampada);
    }
    
    @Override
    public String toString(){
        
        String s = String.format("A caneta %s tem ponta do tamanho %.2f, com %d porcento de carga e esta ",
                this.cor,this.ponta,this.carga);
        s += this.tampada ? "tampada" : "destampada";
        return s;
    }

}
