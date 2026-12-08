package classexamples.module13files.slideexamples;

// Slide 17: Console Output vs File Output
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class ConsoleVsFile {
    public static void main(String[] args) throws FileNotFoundException {
        PrintWriter outFile = new PrintWriter("Hello.txt");

        // Console
        System.out.println("Hello!");

        // File
        outFile.println("Hello!");

        outFile.close();
    }
}
