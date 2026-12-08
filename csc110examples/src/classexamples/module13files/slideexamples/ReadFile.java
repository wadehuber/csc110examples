package classexamples.module13files.slideexamples;
// Slides 11, 12, 14: Reading a file in four steps (Import, Open, Read, Close)
import java.util.Scanner;
import java.io.FileReader;
import java.io.FileNotFoundException;

public class ReadFile {
    public static void main(String[] args) throws FileNotFoundException {
        // Step 2: Open
        Scanner inFile =
            new Scanner(new FileReader("src/classexamples/module13files/slideexamples/StudentGrades.txt"));

        // Step 3: Read until the end of the file
        while ( inFile.hasNextLine() ) {
            String line = inFile.nextLine();
            System.out.println(line);
        }

        // Step 4: Close
        inFile.close();
    }
}
