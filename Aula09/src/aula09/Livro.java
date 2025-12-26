package aula09;

public class Livro implements Publicacao{
    private String titulo;
    private String autor;
    private int totalPaginas;
    private int pagAtual;
    private boolean aberto;
    private Pessoa leitor;
    
//métodos principais
    public void detalhes(){
        System.out.println("Título: " + this.getTitulo());
        System.out.println("Autor: " + this.getAutor());
        System.out.println("Páginas: " + this.getTotalPaginas());
        System.out.println("Leitor atual: " + this.getLeitor().getNome());
        System.out.println("Página atual: " + this.getPagAtual());
        if(this.isAberto()){System.out.println("Livro está aberto");}else{System.out.println("Livro está fechado");}
        pularLinha();
    }
    
//métodos de interface

    @Override
    public void abrir() {
        if(!isAberto()){
            setAberto(true);
            System.out.println("Você abriu o livro na página " + getPagAtual());
            if(getPagAtual() == 0 || getPagAtual() == 1){
                setPagAtual(1);
                System.out.println("Você inicia o livro pela primeira página!");
            }
        }else{
            System.out.println("O livro já está aberto!");
        }
        pularLinha();
    }

    @Override
    public void fechar() {
        if(isAberto()){
            setAberto(false);
            System.out.println("Você fechou o livro");
        }
        else{System.out.println("O livro já está fechado!");
        }
        pularLinha();
    }

    @Override
    public void folhear(int pag) {
        if(!isAberto()){
            abrir();
        }
        setPagAtual(pag);
        System.out.println("Você folheou as " + getTotalPaginas() + " páginas do livro");
        System.out.println("Você parou na página " + getPagAtual());
        pularLinha();
    }

    @Override
    public void avancarPag() {
        if(isAberto()){
            if(getPagAtual()<getTotalPaginas()){
                System.out.println("Você passa para a próxima página");
                setPagAtual(getPagAtual() + 1);
                System.out.println("Página Atual: " + getPagAtual());
            }else{
                System.out.println("Você tenta passar para a próxima página.");
                System.out.println("Mas você já estava na última");
                fechar();
                setPagAtual(1);
            }
        }else{
            System.out.println("Você não pode avançar páginas com o livro fechado");
        }
        pularLinha();
    }

    @Override
    public void voltarPag() {
        if(isAberto()){
            if(getPagAtual()>1){
                System.out.println("Você retornou uma página");
                setPagAtual(getPagAtual()-1);
                System.out.println("Página atual: " + getPagAtual());
            }else{
                System.out.println("Você tenta retornar uma página...");
                System.out.println("Mas está no começo do livro. Você volta a capa");
                fechar();
            }
        }else{
            System.out.println("Você não pode voltar páginas com o livro fechado!");
        }
            pularLinha();
    }
    
    
//Métodos especiais
    public Livro(String titulo, String autor, int totalPaginas, Pessoa leitor) {
        this.titulo = titulo;
        this.autor = autor;
        this.totalPaginas = totalPaginas;
        this.pagAtual = 1;
        this.aberto = false;
        this.leitor = leitor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getTotalPaginas() {
        return totalPaginas;
    }

    public void setTotalPaginas(int totalPaginas) {
        this.totalPaginas = totalPaginas;
    }

    public int getPagAtual() {
        return pagAtual;
    }

    public void setPagAtual(int pagAtual) {
        this.pagAtual = pagAtual;
    }

    public boolean isAberto() {
        return aberto;
    }

    public void setAberto(boolean aberto) {
        this.aberto = aberto;
    }

    public Pessoa getLeitor() {
        return leitor;
    }

    public void setLeitor(Pessoa leitor) {
        this.leitor = leitor;
    }
    
    private void pularLinha(){
        System.out.println("");
    }
}
