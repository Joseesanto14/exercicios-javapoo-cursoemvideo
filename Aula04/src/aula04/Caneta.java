/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package aula04;

 
public class Caneta {
    private String nome;
    private float ponta;
    private String modelo;
    private boolean tampada;
    
    public void Caneta(String nome, float ponta, String modelo){
        this.nome = nome;
        this.ponta = ponta;
        this.modelo = modelo;
        this.tampada = true;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public float getPonta(){
        return ponta;
    }
    
    public void setPonta(float ponta){
        this.ponta = ponta;
    }
    
    public String getModelo(){
        return modelo;
    }
    
    public void setModelo(String modelo){
        this.modelo = modelo;
    }
    
    public boolean isTampada(){
        return tampada;
    }
    
    public void setTampada(boolean tampada){
        this.tampada = tampada;
    }
    
    public void status(){
        System.out.println("Caneta: "+ this.getNome());
        System.out.println("Tamanho da ponta: " + this.getPonta());
        System.out.println("Modelo da caneta: " + this.getModelo());
        System.out.println("Está tampada? R: " + this.isTampada());
    }

}


