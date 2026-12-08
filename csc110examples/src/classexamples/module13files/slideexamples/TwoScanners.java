package classexamples.module13files.slideexamples;
// Slide 28: Using Two Scanner Objects
// inFile reads records from the file; tokens processes fields within a record.
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class TwoScanners {
    public static void main(String[] args) {
        try (Scanner inFile =
                 new Scanner(new FileReader("StudentGrades.txt"))) {

            while (inFile.hasNextLine()) {
                String line = inFile.nextLine();

                try (Scanner tokens = new Scanner(line)) {
                    tokens.useDelimiter(",");

                    String name = tokens.next();
                    int exam1 = tokens.nextInt();
                    int exam2 = tokens.nextInt();
                    int exam3 = tokens.nextInt();

                    // Process this student's data
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Cannot open input file.");
        }
    }
}
