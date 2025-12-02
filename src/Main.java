import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String [] days = {"Bazar ertəsi", "Çərşənbə axşamı", "Çərşənbə", "Cümə axşamı", "Cümə", "Şənbə", "Bazar"};
        double [] temperatures = {20.0, 21.5, 24.0, 19.5, 22.0, 25.0, 23.0};
        double sum = 0;
        double maxTemp = temperatures[0];
        String hottestDay = days[0];
        for (int i = 0; i < temperatures.length; i++) {

            double temp = temperatures[i];
            sum += temp;

            if (temp > maxTemp) {
                maxTemp = temp;
                hottestDay = days[i];
            }
        }
        double average = sum / temperatures.length;                                  // Orta temperatur

        System.out.println("Temperaturlar: [20.0, 21.5, 24.0, 19.5, 22.0, 25.0, 23.0]");            // Çıxış
        System.out.println("Həftəlik orta temperatur: " + String.format("%.2f", average) + " dərəcə");
        System.out.println("Ən yüksək temperatur: " + maxTemp + " dərəcə (" + hottestDay + ")");

        System.out.print("\nGün nömrəsini daxil edin (1-7): ");
        int dayNumber = sc.nextInt();

        // Daxil edilən gün nömrəsinin düzgünlüyünü yoxlamaq
        if (dayNumber >= 1 && dayNumber <= 7) {
            int index = dayNumber - 1;  // massiv indeksinə çevrilir
            System.out.println("Seçilmiş gün: " + days[index]);
            System.out.println("Temperatur: " + temperatures[index] + " dərəcə");
        } else {
            System.out.println("Yanlış gün nömrəsi daxil etdiniz! (1-7 daxil edin)");
        }

    }
}