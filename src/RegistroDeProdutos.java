import java.util.Locale;

public class RegistroDeProdutos {

    public static void main(String[] args) {
        // Inicialização de variáveis baseada no exercício de fixação [cite: 228, 229, 232, 235]
        String product1 = "Computer";
        String product2 = "Office desk";
        int age = 30;
        int code = 5290;
        char gender = 'F';
        double price1 = 2100.0;
        double price2 = 650.50;
        double measure = 53.234567;

        // Saída de dados formatada [cite: 241, 260]
        System.out.println("Products:");
        System.out.printf("%s, which price is $ %.2f%n", product1, price1);
        System.out.printf("%s, which price is $ %.2f%n", product2, price2);
        System.out.println();

        // Uso de marcadores: %d (inteiro), %c (char) e %n (quebra de linha) [cite: 208, 210, 264]
        System.out.printf("Record: %d years old, code %d and gender: %c%n", age, code, gender);
        System.out.println();

        System.out.printf("Measure with eight decimal places: %.8f%n", measure);
        System.out.printf("Rounded (three decimal places): %.3f%n", measure);

        // Alterando o Locale para usar ponto ao invés de vírgula nos decimais [cite: 268, 269]
        Locale.setDefault(Locale.US);
        System.out.printf("US decimal point: %.3f%n", measure);
    }
}
