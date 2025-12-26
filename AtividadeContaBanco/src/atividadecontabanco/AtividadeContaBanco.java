
package atividadecontabanco;


public class AtividadeContaBanco {

   
    public static void main(String[] args) {
        ContaBanco c2 = new ContaBanco();
        
        c2.ContaBanco(002, "CP", "Cleuza");
        
        c2.abrirConta();
        
        c2.sacar(150);
        c2.depositar(20);
        
        c2.extrato();
        
        c2.pagarMensal();
        c2.fecharConta();
    }
    
}
