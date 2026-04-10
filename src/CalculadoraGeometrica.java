public class CalculadoraGeometrica {

    public static void main(String[] args) {
        // Declaração de variáveis para calcular a área de um trapézio [cite: 305]
        double b, B, h, area;

        // Boa prática: indicar o tipo do número (.0 para double)
        b = 6.0;
        B = 8.0;
        h = 5.0;

        // A expressão é calculada e o resultado armazenado na variável [cite: 287, 288]
        area = (b + B) / 2.0 * h; // [cite: 319]

        System.out.println("--- Calculadora de Área de Trapézio ---");
        System.out.println("Base menor: " + b);
        System.out.println("Base maior: " + B);
        System.out.println("Altura: " + h);
        System.out.println("Área calculada: " + area);
    }
}
