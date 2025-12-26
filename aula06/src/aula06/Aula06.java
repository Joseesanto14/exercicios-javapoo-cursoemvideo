/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula06;

interface Controlador{
    public abstract void ligar();
    public abstract void desligar();
    public abstract void abrirMenu();
    public abstract void fecharMenu();
    public abstract void maisVolume();
    public abstract void menosVolume();
    public abstract void ligarMudo();
    public abstract void desligarMudo();
    public abstract void play();
    public abstract void pause();
}

public class Aula06 {
    public static void main(String[] args) {
        
        ControleRemoto c1 = new ControleRemoto();
        
        c1.ligar();
        c1.play();
        
        c1.maisVolume(); c1.maisVolume(); c1.maisVolume(); c1.maisVolume();
        
        c1.abrirMenu();
        c1.fecharMenu();
        
        
        c1.menosVolume();   
        c1.desligar();
        
        c1.abrirMenu();
    }
}
