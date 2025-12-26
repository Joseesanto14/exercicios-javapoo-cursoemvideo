package aula07;

import static java.lang.Math.random;
import static java.lang.Math.round;

public class Luta {
    private Lutador desafiado;
    private Lutador desafiante;
    private int rounds;
    private boolean aprovada;
    
    public void marcarLuta(Lutador desafiado, Lutador desafiante,int rounds){
        this.desafiado = desafiado;
        this.desafiante = desafiante;
        this.rounds = rounds;
        aprovada = this.rounds>0 && this.desafiado.getCategoria().equals(this.desafiante.getCategoria()) && !this.desafiado.equals(this.desafiante);
        
        if(aprovada){
            System.out.println("Foi marcada a luta para a categoria " + this.desafiante.getCategoria());
            System.out.println("Desafiado: " + getDesafiado());
            System.out.println("Desafiante: " + getDesafiante());
            System.out.println("Rounds: " + getRounds());
        }else{
            System.out.println("A luta não pôde ser marcada pois é inválida");
            System.out.println("Regras: necessário pelo menos 1 round, e os lutadores precisam ser da mesma categoria");
            this.desafiado = null;
            this.desafiante = null;
            this.rounds = 0;
        }
        System.out.println("");
    }
    
    public void lutar(){
        if(aprovada){
            desafiante.apresentar();
            desafiado.apresentar();
            System.out.println("E então, que comece a luta!!!");
            System.out.println("");
            
            int vitRoundDesafiante = 0, vitRoundDesafiado = 0;
            
            for(int i=0;i<getRounds();i++){
                int r = (int)round((0 + random() * (1-0)));
                
                switch(r){
                    case 0:
                        vitRoundDesafiante++;
                        System.out.println("Quem levou o " + (i+1) + "° round foi o " + desafiante);
                        break;
                        
                    case 1:
                        vitRoundDesafiado++;
                        System.out.println("Quem levou o " + (i+1) + "° round foi o " + desafiado);
                        break;
                    default:
                        System.out.println("Erro wtf, ngm ganhou o round?");
                }
                
                System.out.println("");
                
                if(vitRoundDesafiante > rounds/2 || vitRoundDesafiado > rounds/2){ break;}
            }
            
            if(vitRoundDesafiante > vitRoundDesafiado){
                desafiante.ganharLuta();
                desafiado.perderLuta();
                System.out.println("O vencedor foi o Lutador " + desafiante + " !!!");
            }else if(vitRoundDesafiado > vitRoundDesafiante){
                desafiante.perderLuta();
                desafiado.ganharLuta();
                System.out.println("O vencedor foi o lutador " + desafiado + " !!!");
            }else{
                desafiante.empatarLuta();
                desafiado.empatarLuta();
                System.out.println("E terminamos a luta em um empate!!!");
            }
            System.out.println("");
        }
    }

    public Lutador getDesafiado() {
        return desafiado;
    }

    public Lutador getDesafiante() {
        return desafiante;
    }

    public int getRounds() {
        return rounds;
    }

    public boolean isAprovada() {
        return aprovada;
    }
}
