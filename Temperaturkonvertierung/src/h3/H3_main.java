package h3;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class H3_main {
    public static void main(String[] args) {
        float celsiusFloat = 14.2f;
        float fahrenheitFloat;

        double celsiusDouble = 14.2;
        double fahrenheitDouble;

        fahrenheitFloat = celsiusFloat * 9 / 5 + 32;

        fahrenheitDouble = celsiusDouble * 9 / 5 + 32;

        // Ausgabe der Ergebnisse
        System.out.println("=== Konvertierung von Celsius in Fahrenheit ===");
        System.out.println();

        System.out.println("Mit float-Variablen:");
        System.out.println("Celsius:    " + celsiusFloat);
        System.out.println("Fahrenheit: " + fahrenheitFloat);
        System.out.println();

        System.out.println("Mit double-Variablen:");
        System.out.println("Celsius:    " + celsiusDouble);
        System.out.println("Fahrenheit: " + fahrenheitDouble);
        System.out.println();

        System.out.println("Unterschied: " + Math.abs(fahrenheitFloat - fahrenheitDouble));
        System.out.println();
        System.out.println("Der Rundungsfehler bei float ist deutlich sichtbar!");

    }
}