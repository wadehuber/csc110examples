package classexamples.module13files.slideexamples;
// Slide 29: An Alternative: String.split()
public class SplitParse {
    public static void main(String[] args) {
        String line = "Donald Duck,90,80,90";

        String[] fields = line.split(",");

        String name = fields[0];

        int exam1 = Integer.parseInt(fields[1]);
        int exam2 = Integer.parseInt(fields[2]);
        int exam3 = Integer.parseInt(fields[3]);
    }
}
