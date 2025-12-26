 
package atividadecontabanco;

 
public class ContaBanco {
    public int numConta;
    protected String tipo;
    private String dono;
    private double saldo;
    private boolean status;
    
    public void ContaBanco(int numConta, String tipo, String dono){
        this.status = false;
        this.saldo = 0;
        this.numConta = numConta;
        this.tipo = tipo;
        this.dono = dono;
    }

    public int getNumConta() {
        return numConta;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDono() {
        return dono;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean isStatus() {
        return status;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
    
    public void abrirConta(){
        if (!this.isStatus()){
            this.setStatus(true);
            System.out.println("Conta aberta, estamos felizes de tê-lo(a) por aqui " + this.getDono());
            
            if ("CC".equals(this.getTipo())){
                this.setSaldo(saldo += 50);
                System.out.println("Por ter aberto uma conta corrente você ganhou um bônus de R$ 50,00!");
            }else {if ("CP".equals(this.getTipo())){
                this.setSaldo(saldo+= 150);
                System.out.println("Por ter aberto uma conta poupança você ganhou um bônus de R$ 150,00!");
                }
            }
        }else{
            System.out.println("A conta já foi aberta");
        }
    }
    
    public void fecharConta(){
        if(this.isStatus()){
           
            if(this.getSaldo() < 0){ System.out.println("Você não pode fechar a conta em dívida!");}
            else if (this.getSaldo() > 0){System.out.println("Você não pode fechar a conta com saldo nela!");}
            else{
                this.setStatus(false);
                System.out.println("Conta fechada com sucesso!");
                }
        }else{
            System.out.println("Sua conta já está fechada!");
        }
    }
    
    public void depositar(double valor){
        if(this.isStatus()){
            this.setSaldo(this.getSaldo() + valor) ;
            System.out.println("Depositado R$" + valor + " em sua conta");
            System.out.println("Saldo atual: R$" + saldo);
        }else{
            System.out.println("Não é possível depositar valores com a conta desativada!");
        }
    }
    
    public void sacar(double valor){
        if(this.isStatus()){
            if (this.getSaldo() <= 0){
                System.out.println("Você não pode sacar dinheiro sem saldo na conta!");
            }else if (valor > this.getSaldo()){
                System.out.println("Você não pode sacar um valor maior que seu saldo!");
            }else{
                this.setSaldo(saldo -= valor); 
                System.out.println("Saque realizado com sucesso!");
                System.out.println("Seu saldo agora é de: R$" + this.getSaldo());
            }
        }else{
            System.out.println("Você não pode sacar valores com a conta desativada");
        }
    }
    
    public void pagarMensal(){
        if (this.isStatus()){
            switch (this.getTipo()){
                case "CC":
                    if(this.getSaldo() < 12.0){
                        System.out.println("Você não tem saldo o suficiente para pagar a mensalidade!");
                    }
                    else{
                        this.setSaldo(saldo -= 12.0);
                        System.out.println("Você pagou a mensalidade da conta, Obrigado.");
                    }
                    break;
                case "CP":
                    if(this.getSaldo() < 20.0){
                        System.out.println("Você não tem saldo o suficiente para pagar a mensalidade!");
                    }
                    else{
                    this.setSaldo(saldo -= 20.0);
                    System.out.println("Você pagou a mensalidade da conta, Obrigado.");
                    }
                    break;
                default:
                    System.out.println("Tipo de conta inválida");    
            }
            System.out.println("Saldo atual: R$" + this.getSaldo());
        }else{
            System.out.println("Você não pode pagar a mensalidade de uma conta fechada");
        }
    }
    
    public void extrato(){
        if (this.isStatus()){
            System.out.println("==========================");
            System.out.println("Dono da conta: " + this.getDono());
            System.out.println("Número da conta: " + this.getNumConta());
            System.out.println("Tipo da Conta: " + this.getTipo());
            System.out.println("Saldo: R$" + this.getSaldo());
            System.out.println("==========================");
        }else{
            System.out.println("Sua conta está fechada, não pode pedir extratos");
        }
        
    }
}
