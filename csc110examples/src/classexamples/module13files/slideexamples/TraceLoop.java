package classexamples.module13files.slideexamples;
// Slide 13: Check Your Understanding - Trace the Loop
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class TraceLoop {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner inFile =
            new Scanner(new FileReader("StudentGrades.txt"));

        int count = 0;

        while (inFile.hasNextLine()) {
            String line = inFile.nextLine();
            count++;
        }

        System.out.println(count);

        inFile.close();
    }
}
