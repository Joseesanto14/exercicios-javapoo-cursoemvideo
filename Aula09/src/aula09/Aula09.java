package aula09;

public class Aula09 {

    public static void main(String[] args) {
        Pessoa roberta = new Pessoa("Roberta", 20, "F");
        roberta.fazerAniversario();
        
        Livro senhorDosAneis = new Livro("The Lord of the Rings (O Senhor dos Anéis)", "John Ronald Reuel Tolkien", 1280, roberta);
        
        senhorDosAneis.detalhes();
        
        senhorDosAneis.abrir();
        
        senhorDosAneis.avancarPag();
        
        senhorDosAneis.voltarPag();
        senhorDosAneis.voltarPag();
        
        senhorDosAneis.voltarPag();
        senhorDosAneis.avancarPag();
        
        senhorDosAneis.folhear(50);
        
        senhorDosAneis.fechar();
        
        senhorDosAneis.abrir();
        senhorDosAneis.folhear(1279);
        
        senhorDosAneis.avancarPag();
        senhorDosAneis.avancarPag();
        
        senhorDosAneis.detalhes();
    }
    
}
