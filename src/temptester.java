import java.util.Random;
import java.util.Scanner;

public class temptester {
    static void main(String[] args) {
        temperature[] temps = new temperature[5];
        Scanner scanner = new Scanner(System.in);
        double totalreading = 0.0;
        for (int i = 0; i < 5; i++) {
            System.out.println("enter location: " + (i+1) + ": ");
            String location = scanner.nextLine();
            System.out.println("enter temperature: " + (i+1) + ": ");
            double reading = scanner.nextDouble();
            scanner.nextLine();

            temps[i] = new temperature(location, reading);
            totalreading += temps[i].getReading();

        }
        double averagereading = totalreading/5.0;
        System.out.println("average reading is: " + averagereading);


    }
}
