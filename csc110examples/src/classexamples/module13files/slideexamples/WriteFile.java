package classexamples.module13files.slideexamples;
// Slides 21, 22: Writing a file in four steps (Import, Open, Write, Close)
import java.io.PrintWriter;  // character writer
import java.io.FileNotFoundException;

public class WriteFile {
    public static void main(String[] args) throws FileNotFoundException {
        // Step 2: Open
        PrintWriter outFile =
            new PrintWriter("src/classexamples/module13files/slideexamples/GradeReport.txt");

        // Step 3: Write
        outFile.println("Student Grade Report");
        outFile.println("Donald Duck: 86.67");
        outFile.println("Minnie Mouse: 93.33");

        // Step 4: Close
        outFile.close();
    }
}
