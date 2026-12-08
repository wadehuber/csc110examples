package classexamples.module13files.slideexamples;
// Slide 31: Putting It All Together (Read -> Parse -> Process -> Write)
// Combines slides 15, 23, 28, and 31. Produces GradeReport.txt as shown on slide 19.
// Note: this is also a complete solution to the "Your Turn" exercise on slide 33
// (without the highest-average challenge).
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.Scanner;

public class GradeReport {
    public static void main(String[] args) {
    	
    	String dir = "src/classexamples/module13files/slideexamples/";
        String inFileName  = dir + "StudentGrades.txt";
        String outFileName = dir + "GradeReport.txt";
        
        try (Scanner inFile = new Scanner(new FileReader(inFileName));
                PrintWriter outFile = new PrintWriter(outFileName)) {
        	
            outFile.println("Student Grade Report");
            outFile.println();

            while (inFile.hasNextLine()) {
                String line = inFile.nextLine();

                try (Scanner tokens = new Scanner(line)) {
                    tokens.useDelimiter(",");

                    String name = tokens.next();
                    int exam1 = tokens.nextInt();
                    int exam2 = tokens.nextInt();
                    int exam3 = tokens.nextInt();

                    // Calculate the average
                    double avg =
                        (exam1 + exam2 + exam3) / 3.0;

                    // Write the result
                    outFile.printf("%s: %.2f%n", name, avg);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Cannot open file.");
        }
    }
}
