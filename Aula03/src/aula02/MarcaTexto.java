/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula02;

/**
 *
 * @author José Elias
 */
public class MarcaTexto {
    String formato;
    String corTinta;
    boolean tampado;
    String cheiro;
    int carga;
    double tamanhoPonta;
    String estado;
    String validade;
    
    void tampar(){
        this.tampado = true;
    }
    
    void destampar(){
        this.tampado = false;
    }
    
    void destacar(String texto){
        if(this.tampado){System.out.println("Não consigo destacar, estou tampado!");}
        else{System.out.println("Estou destacando " + texto);
        this.carga -= 1;}
    }
    
    void trocarCarga(){
        this.carga = 100;
    }
}
