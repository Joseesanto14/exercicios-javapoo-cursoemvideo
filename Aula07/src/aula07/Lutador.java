package aula07;

public class Lutador {
    private String nome;
    private String nacionalidade;
    private int idade;
    private float altura;
    private float peso;
    private String categoria;
    private int vitorias;
    private int derrotas;
    private int empates;

    public Lutador(String nome, String nacionalidade, int idade, float altura, float peso, int vitorias, int derrotas, int empates) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
        setCategoria();
        this.vitorias = vitorias;
        this.derrotas = derrotas;
        this.empates = empates;
    }
    
    public void apresentar(){
        System.out.println("Com vocês o Lutador....: " + nome);
        System.out.println("Nacionalidade: " + nacionalidade);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Altura: " + altura + "m");
        System.out.println("Pesando: " + peso + "Kg");
        System.out.println("Com " + vitorias + " vitórias, " + derrotas + " derrotas e " + empates + " empates");
        System.out.println("");
    }
    
    public void status(){
        System.out.println(getNome());
        System.out.println("PESO: " + getCategoria());
        System.out.println(getVitorias() + " VITÓRIAS");
        System.out.println(getDerrotas() + " DERROTAS");
        System.out.println(getEmpates() + " EMPATES");
        System.out.println("");
    }
    
    public void ganharLuta(){
        setVitorias(getVitorias() + 1);
    }
    
    public void perderLuta(){
        setDerrotas(getDerrotas() + 1);
    }
    
    public void empatarLuta(){
        setEmpates(getEmpates() + 1);
    }
    
    public String getNome(){
        return nome;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public float getPeso(){
        return peso;
    }
    
    public void setPeso(float peso){
        this.peso = peso;
        setCategoria();
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public String getCategoria() {
        return categoria;
    }

    private void setCategoria() {
        if (peso <52.2f){
            categoria = "Inválido";
        }else if (peso <= 70.3f){
            categoria = "Leve";
        }else if (peso<=83.9f){
            categoria = "Médio";
        }else if (peso<=120.2){
            categoria = "Pesado";
        }else{
            categoria = "Inválido";
        }
    }

    public int getVitorias() {
        return vitorias;
    }

    public void setVitorias(int vitorias) {
        this.vitorias = vitorias;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public void setDerrotas(int derrotas) {
        this.derrotas = derrotas;
    }

    public int getEmpates() {
        return empates;
    }

    public void setEmpates(int empates) {
        this.empates = empates;
    }
    
    @Override
    public String toString(){
        return nome;
    }
}
