package mapa.retangulo;

public class Retangulo {
    double largura;
    double altura;
    double areaTriangulo;

    public void calcularArea(double largura, double altura) {
        areaTriangulo = (largura * altura) / 2;
        System.out.println(areaTriangulo);
    }
}
