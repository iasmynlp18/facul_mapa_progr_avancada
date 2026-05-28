package mapa.funcionario;

public class Gerente extends Funcionario {

    @Override
    public void calcularBonus(double salario) {
        salario = (salario * 20) / 100;

        System.out.println("Porcentagem de bonus: ");
        System.out.println(20);

        System.out.println("Valor do bonus: ");
        System.out.println(salario);

    }
}
