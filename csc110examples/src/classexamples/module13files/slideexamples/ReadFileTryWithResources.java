package classexamples.module13files.slideexamples;
// Slide 15: Automatically Closing Files with Try-with-Resources
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class ReadFileTryWithResources {
    public static void main(String[] args) {
        try (Scanner inFile =
                 new Scanner(new FileReader("StudentGrades.txt"))) {

            while (inFile.hasNextLine()) {
                System.out.println(inFile.nextLine());
            }

        } catch (FileNotFoundException e) {
            System.out.println("Cannot open input file.");
        }
    }
}
