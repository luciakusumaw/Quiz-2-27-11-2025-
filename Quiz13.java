import java.util.Scanner;
public class Quiz13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double bicyclePrice = 1000000;
        double disc = 0.05;

        double sales [][] = new double[5][4];
        sales[0] = new double[] {2, 3, 4, 6};
        sales[1] = new double[] {3, 3, 3, 2};
        sales[2] = new double[] {4, 4, 5, 5};
        sales[3] = new double[] {1, 3, 3, 8};
        sales[4] = new double[] {2, 2, 2, 2};

        System.out.println("\nMenu: ");
        System.out.println("1. Show sales summary");
        System.out.println("2. Show total sales per month");
        System.out.print("Choose: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
            System.out.println("\n=== SALES SUMMARY (IDR) ===");
            String[] names = {"Sito", "Semi", "Risma", "Vero", "Barri"};
            String[] months = {"Jan", "Feb", "Mar", "Apr"};

            for (String m : months) {
            System.out.printf("%14s", m);
            }
            System.out.println();
            for (int i = 0; i < sales.length; i++) {
                System.out.printf("%-10s", names[i]);
            for (int month = 0; month < sales[i].length; month++) {
                double amount = sales[i][month] * bicyclePrice;
                    if (month == 1) { 
                        amount -= amount * disc;
                    }
                    System.out.printf("%12.0f", amount);
                    }
                System.out.println();
                }
            break;
            case 2:
            System.out.println("\n--- TOTAL SALES PER MONTH (IDR) ---");
            for (int month = 0; month < 4; month++) {
                double total = 0;
                    for (int i = 0; i < 5; i++) {
                        double amount = sales[i][month] * bicyclePrice;
                        if (month == 1) amount -= amount * disc;
                        total += amount;
                    }

            System.out.printf("%s: %.0f\n",
            switch (month) {
            case 0 -> "January";
            case 1 -> "February";
            case 2 -> "March";
            case 3 -> "April";
            default -> "";
            }, total); 
        }
            break;
            default:
            System.out.println("Invalid option.");
        }

        sc.close();
    }
}
