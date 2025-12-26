/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula02;


public class Treino {
    double duracao;
    double tempoDescanso;
    String tipoTreino;
    String instrutor;
    String dificuldade;
    String[] exercicios = new String[5];
    String[] musculosUsados = new String[5];
    String[] equipamentos = new String[5];
    
    void iniciarTreino(double duracao,double tempoDescanso,String tipoTreino,String instrutor,String dificuldade,String[] 
            exercicios,String[] musculosUsados,String[] equipamentos){
    this.duracao = duracao;
    this.tempoDescanso = tempoDescanso;
    this.tipoTreino = tipoTreino;
    this.instrutor = instrutor;
    this.dificuldade = dificuldade;
    this.exercicios = exercicios;
    this.musculosUsados = musculosUsados; 
    this.equipamentos = equipamentos;
    }
    
    void finalizarTreino(){
        
    }
    
    void pausarTreino(){
        
    }
    
    void fazerExercicio(String exercicio, double duracaoMinutos){
        System.out.println("Fazendo o exercicio " + exercicio + " por " + duracaoMinutos + " minutos");
        this.duracao -= duracaoMinutos;
    }
    
    void encurtarTreino(double tempo){
        this.duracao -= tempo;
    }
    
    void alongarTreino(double tempo){
        this.duracao += tempo;
    }
    
    void beberBebida(String bebida){
        
    }
    
    void irBanheiro(){
        
    }
    
    void chamarInstrutor(){
        System.out.println("Chamando o instrutor: " + this.instrutor);
    }
}
