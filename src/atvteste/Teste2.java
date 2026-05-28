package atvteste;

public class Teste2 {
    public static void main(String[] args) {
        int nivel = 2;
        int pontuacao = 10;

        switch (nivel) {
            case 1:
                pontuacao += 5;
            case 2:
                pontuacao += 10;
            case 3:
                pontuacao += 20;
                System.out.println(pontuacao);
                break;
            case 4:
                pontuacao += 30;
        }
    }
}
