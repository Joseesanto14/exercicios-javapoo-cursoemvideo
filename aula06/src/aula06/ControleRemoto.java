package aula06;

public class ControleRemoto implements Controlador{
    private int volume;
    private boolean ligado;
    private boolean tocando;
    
    public ControleRemoto(){
        volume = 50;
        ligado = false;
        tocando = false;
    }

    private int getVolume() {
        return volume;
    }

    private void setVolume(int volume) {
        this.volume = volume;
    }

    private boolean isLigado() {
        return ligado;
    }

    private void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    private boolean isTocando() {
        return tocando;
    }

    private void setTocando(boolean tocando) {
        this.tocando = tocando;
    }

    @Override
    public void ligar() {
        setLigado(true);
    }

    @Override
    public void desligar() {
        setLigado(false);
    }

    @Override
    public void abrirMenu() {
        
        if(this.isLigado()){
            System.out.println("Ligado");
        }else{
            System.out.println("Não está ligado");
        }
        
        if (this.isTocando()){
            System.out.println("Tocando");
        }else{
            System.out.println("Não está tocando");
        }
        
        System.out.print("Volume: ");
        for (int i=1;i<=getVolume();i++){
            System.out.print("|");
        }
        System.out.println("");
    }

    @Override
    public void fecharMenu() {
        System.out.println("Fechando Menu...");
    }

    @Override
    public void maisVolume() {
        if(isLigado() && getVolume() < 100){
            setVolume(getVolume() + 5);
        }
    }

    @Override
    public void menosVolume() {
        if(isLigado() && getVolume() > 0){
            setVolume(getVolume() - 5);
        }
    }

    @Override
    public void ligarMudo() {
        if(isLigado() && getVolume() > 0){
            setVolume(0);
        }
    }

    @Override
    public void desligarMudo() {
        if(isLigado() && getVolume() == 0){
            setVolume(50);
        }
    }

    @Override
    public void play() {
        if(isLigado() && ! isTocando()){
            setTocando(true);
        }
    }

    @Override
    public void pause() {
        if(isLigado() && isTocando()){
            setTocando(false);
        }
    }
}
