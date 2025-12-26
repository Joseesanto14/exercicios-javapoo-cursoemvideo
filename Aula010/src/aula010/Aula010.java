package aula010;

public class Aula010 {

    public static void main(String[] args) {
        Pessoa p1;
        Aluno p2;
        Professor p3;
        Funcionario p4;
        
        p1 = new Pessoa("Pedro",18, "M");
        p2 = new Aluno(001, "Informática", "Maria", 23, "F");
        p3 = new Professor("Matemática", 2500.75f, "Cláudio", 35, "M");
        p4 = new Funcionario("Estoque", false, "Fabiana", 29, "F");
        
        p1.fazerAniversario();
        p2.cancelarMatricula();
        p3.receberAumento(10);
        p4.mudarTrabalho();
        
        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());
        System.out.println(p4.toString());
    }
    
}
