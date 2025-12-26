package aula014;

public class Video implements AcoesVideo{
    private String titulo;
    private int avaliacao;
    private int views;
    private int curtidas;
    private boolean reproduzindo;

    public Video(String titulo) {
        this.titulo = titulo;
        this.avaliacao = 1;
        this.views = 0;
        this.curtidas = 0;
        this.reproduzindo = false;
    }
    

    @Override
    public void play() {
        setReproduzindo(true);
        System.out.println("Reproduzindo");
    }

    @Override
    public void pause() {
        setReproduzindo(false);
        System.out.println("Pausado");
    }

    @Override
    public void like() {
        setCurtidas(curtidas++);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(int avaliacao) {
        int nova = 0;
        
        nova = (int) (this.avaliacao + avaliacao)/this.views;
        this.avaliacao = nova;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public void setCurtidas(int curtidas) {
        this.curtidas = curtidas;
    }

    public boolean isReproduzindo() {
        return reproduzindo;
    }

    public void setReproduzindo(boolean reproduzindo) {
        this.reproduzindo = reproduzindo;
    }

    @Override
    public String toString() {
        return "Video - " + "titulo: " + titulo + ", avaliacao: " + avaliacao + 
                ", views: " + views + ", curtidas: " + curtidas + 
                ", reproduzindo: " + reproduzindo + '}';
    }
    
}
