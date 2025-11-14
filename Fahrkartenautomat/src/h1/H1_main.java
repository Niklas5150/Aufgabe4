package h1;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class H1_main {
    public static void main(String[] args) {
        int zone = 3;
        double price = 0.0;

        // Preisberechnung mit switch-Anweisung
        switch (zone) {
            case 1:
                price = 2.00;
                break;
            case 2:
                price = 2.35;
                break;
            case 3:
            case 4:
                price = 2.85;
                break;
            case 5:
                price = 3.55;
                break;
            default:
                // Für alle Zonen ab 6
                if (zone >= 6) {
                    price = 4.00;
                }
                break;
        }

        // Ausgabe des Ergebnisses
        System.out.println("Anzahl der Zonen: " + zone);
        System.out.println("Preis des Tickets: " + price + "€");
    }
}