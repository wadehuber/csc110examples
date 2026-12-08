package classexamples.module13files.slideexamples;
// Slide 27: Breaking Apart a String Using Scanner
import java.util.Scanner;

public class ScannerParse {
    public static void main(String[] args) {
        String line = "Donald Duck,90,80,90";

        try (Scanner tokens =
                 new Scanner(line)) {
            tokens.useDelimiter(",");

            String name = tokens.next();
            int exam1 = tokens.nextInt();
            int exam2 = tokens.nextInt();
            int exam3 = tokens.nextInt();
        }
    }
}
