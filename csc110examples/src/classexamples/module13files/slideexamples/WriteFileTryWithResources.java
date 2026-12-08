package classexamples.module13files.slideexamples;
// Slide 23: Writing Files with try-with-resources
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class WriteFileTryWithResources {
    public static void main(String[] args) {
        try (PrintWriter outFile =
                 new PrintWriter("GradeReport.txt")) {

            outFile.println("Student Grade Report");
            outFile.println("Donald Duck: 86.67");

        } catch (FileNotFoundException e) {
            System.out.println("Cannot open output file.");
        }
    }
}
