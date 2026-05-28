package mapa.funcionario;

public class Funcionario {
    private String nome;
    private double salario;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void calcularBonus(double salario) {
        salario = (salario * 10) / 100;

        System.out.println("Porcentagem de bonus: ");
        System.out.println(10);

        System.out.println("Valor do bonus: ");
        System.out.println(salario);
    }
}
