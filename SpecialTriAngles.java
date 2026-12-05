import java.lang.Math;
import java.util.Scanner;

public class SpecialTriAngles {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        SohCahToa sct = new SohCahToa();
        
        String loop;
        double angle;
        int function;
        
        do {
        System.out.println("===== TriAngle Calulations =====");
        System.out.println("Special Angles only!");
        System.out.println("Special Angles: ( 0, 15, 30, 45, 60, 75, 90 )");
        System.out.println("Choose a Trigonometric Function");
        System.out.println("1.\tSine");
        System.out.println("2.\tCosine");
        System.out.println("3.\tTangent");
        System.out.print("Function: ");
        function = scan.nextInt();
        
        switch (function) {
            case 1:
                System.out.println("\n--- Calculating for Sine ---");
                System.out.println("Special Angles: ( 0, 15, 30, 45, 60, 75, 90 )");
                System.out.print("Enter angle: ");
                angle = scan.nextDouble();
                if (angle == 0 || angle == 15 || angle == 30 || angle == 45 || angle == 60 || angle == 75 || angle == 90) {
                System.out.print("\nSine " + angle + " is approximately ");
                System.out.printf("%.4f", sct.sin(angle));
                } else {
                    System.out.print("\nSine " + angle + " is not supported by this calculator!!!");
                    System.out.print(sct.sin(angle));
                }
                break;
            case 2:
                System.out.println("\n--- Calculating for Cosine ---");
                System.out.println("Special Angles: ( 0, 15, 30, 45, 60, 75, 90 )");
                System.out.print("Enter angle: ");
                angle = scan.nextDouble();
                if (angle == 0 || angle == 15 || angle == 30 || angle == 45 || angle == 60 || angle == 75 || angle == 90) {
                System.out.print("\nCosine " + angle + " is approximately ");
                System.out.printf("%.4f", sct.cos(angle));
                } else {
                    System.out.print("\nCosine " + angle + " is not supported by this calculator!!!");
                    System.out.print(sct.cos(angle));
                }
                break;
            case 3:
                System.out.println("\n--- Calculating for Tangent ---");
                System.out.println("Special Angles: ( 0, 15, 30, 45, 60, 75, 90 )");
                System.out.print("Enter angle: ");
                angle = scan.nextDouble();
                if (angle == 0 || angle == 15 || angle == 30 || angle == 45 || angle == 60 || angle == 75 || angle == 90) {
                System.out.print("\nTangent " + angle + " is approximately ");
                System.out.printf("%.4f", sct.tan(angle));
                } else {
                    System.out.print("\nTangent " + angle + " is not supported by this calculator!!!");
                    System.out.print(sct.tan(angle));
                }
                break;
            default:
                System.out.print("--- Unknown Input! ---");
        }
        System.out.print("\n\nWould you like to redo calculations? [Y/N] ");
        loop = scan.next();
        System.out.println();
        } while (loop.equalsIgnoreCase("Y"));
        
    }
}
