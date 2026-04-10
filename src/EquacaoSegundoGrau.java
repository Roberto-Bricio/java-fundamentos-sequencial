import java.util.Locale;
import java.util.Scanner;

public class EquacaoSegundoGrau {
    public static void main(String[] args) {
        // Antes do Scanner, definimos o Locale para aceitar ponto nos decimais [cite: 400, 401]
        Locale.setDefault(Locale.US);

        // Instanciando o objeto Scanner para ler dados do teclado [cite: 376, 377]
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Resolutor de Equação do 2º Grau ---");
        System.out.println("Digite os valores de a, b e c:");

        // Lendo números com ponto flutuante na mesma linha ou com Enter [cite: 409, 412]
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        // Usando Math.pow para potenciação (b elevado a 2) [cite: 467, 478, 482]
        double delta = Math.pow(b, 2.0) - 4 * a * c; // [cite: 478]

        if (delta < 0) {
            System.out.println("A equação não possui raízes reais (Delta negativo).");
        } else {
            // Usando Math.sqrt para a raiz quadrada de Delta [cite: 460, 479, 481]
            double x1 = (-b + Math.sqrt(delta)) / (2.0 * a); // [cite: 479]
            double x2 = (-b - Math.sqrt(delta)) / (2.0 * a); // [cite: 479]

            System.out.printf("Valor de Delta: %.2f%n", delta);
            System.out.printf("Raiz x1: %.4f%n", x1);
            System.out.printf("Raiz x2: %.4f%n", x2);
        }

        // Boa prática: fechar o Scanner ao final da utilização [cite: 379, 426]
        sc.close();
    }
}