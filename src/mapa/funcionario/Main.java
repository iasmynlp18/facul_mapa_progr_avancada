package mapa.funcionario;

public class Main {
    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario();
        funcionario1.setNome("João Santos");
        System.out.println(funcionario1.getNome());
        funcionario1.calcularBonus(1621.00);

        Gerente gerente1 = new Gerente();
        gerente1.setNome("Lana Fisher");
        System.out.println(gerente1.getNome());
        gerente1.calcularBonus(1621.00);
    }
}
