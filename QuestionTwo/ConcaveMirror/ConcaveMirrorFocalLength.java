import java.util.Scanner;

public class ConcaveMirrorFocalLength {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.print("Enter object distance (u) in cm (negative value for concave mirror): ");
            double objectDistance = -Math.abs(scanner.nextDouble());

            System.out.print("Enter image distance (v) in cm: ");
            double imageDistance = scanner.nextDouble();

            double focalLength = calculateFocalLength(objectDistance, imageDistance);

            System.out.println("Focal length (f): " + focalLength + " cm");

            if (focalLength >= 21.0 && focalLength <= 25.0) {
                System.out.println("The mirror is acceptable.");
            } else {
                System.out.println("The mirror is not acceptable.");
            }
        }
    }

    private static double calculateFocalLength(double objectDistance, double imageDistance) {
        return 1 / ((1 / imageDistance) + (1 / objectDistance));
    }
}