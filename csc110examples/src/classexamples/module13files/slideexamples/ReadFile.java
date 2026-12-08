package classexamples.module13files.slideexamples;
// Slides 11, 12, 14: Reading a file in four steps (Import, Open, Read, Close)
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class ReadFile {
    public static void main(String[] args) throws FileNotFoundException {
        // Step 2: Open
        Scanner inFile =
            new Scanner(new FileReader("StudentGrades.txt"));

        // Step 3: Read until the end of the file
        while ( inFile.hasNextLine() ) {
            String line = inFile.nextLine();
            System.out.println(line);
        }

        // Step 4: Close
        inFile.close();
    }
}
