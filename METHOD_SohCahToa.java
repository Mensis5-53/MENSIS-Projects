public class SohCahToa {
    
    double result;
    
    public double sin(double angle) {
        if (angle == 0) {
            result = 0/2.0;
        } else if (angle == 15) {
            result = (Math.sqrt(3)/2.0) * (Math.sqrt(2)/2.0) - (1/2.0) * (Math.sqrt(2)/2.0);
        } else if (angle == 30) {
            result = 1/2.0;
        } else if (angle == 45) {
            result = Math.sqrt(2)/2.0;
        } else if (angle == 60) {
            result = Math.sqrt(3)/2.0;
        } else if (angle == 75) {
            result = (1/2.0) * (Math.sqrt(2)/2.0) + (Math.sqrt(3)/2.0) * (Math.sqrt(2)/2.0) ;
        } else if (angle == 90) {
            result = Math.sqrt(4)/2.0;
        } else {
            System.out.println("\n\n===== ERROR =====");
            System.out.println("\nUnsupported Angle!");
            System.out.println("Special Angles Only!");
            System.out.println("Special Angles: ( 0, 15, 30, 45, 60, 75, 90 )");
        }
        return result;
    }
    public double cos(double angle) {
        if (angle == 90) {
            result = 0/2.0;
        } else if (angle == 75) {
            result = (Math.sqrt(3)/2.0) * (Math.sqrt(2)/2.0) - (1/2.0) * (Math.sqrt(2)/2.0);
        } else if (angle == 60) {
            result = 1/2.0;
        } else if (angle == 45) {
            result = Math.sqrt(2)/2.0;
        } else if (angle == 30) {
            result = Math.sqrt(3)/2.0;
        } else if (angle == 15) {
            result = (1/2.0) * (Math.sqrt(2)/2.0) + (Math.sqrt(3)/2.0) * (Math.sqrt(2)/2.0) ;
        } else if (angle == 0) {
            result = Math.sqrt(4)/2.0;
        } else {
            System.out.println("\n\n===== ERROR =====");
            System.out.println("\nUnsupported Angle!");
            System.out.println("Special Angles Only!");
            System.out.println("Special Angles: 0, 15, 30, 45, 60, 75, 90");
        }
        return result;
    }
    public double tan(double angle) {
        if (angle == 0) {
            result = (0/2.0) / (Math.sqrt(4)/2.0); // 0
        } else if (angle == 15) {
            result = ((Math.sqrt(3)/2.0) * (Math.sqrt(2)/2.0) - (1/2.0) * (Math.sqrt(2)/2.0)) / ((1/2.0) * (Math.sqrt(2)/2.0) + (Math.sqrt(3)/2.0) * (Math.sqrt(2)/2.0));
        } else if (angle == 30) {
            result = (1/2.0) / (Math.sqrt(3)/2.0);
        } else if (angle == 45) {
            result = (Math.sqrt(2)/2.0) / (Math.sqrt(2)/2.0);
        } else if (angle == 60) {
            result = (Math.sqrt(3)/2.0) / (1/2.0);
        } else if (angle == 75) {
            result = ((1/2.0) * (Math.sqrt(2)/2.0) + (Math.sqrt(3)/2.0) * (Math.sqrt(2)/2.0)) / ((Math.sqrt(3)/2.0) * (Math.sqrt(2)/2.0) - (1/2.0) * (Math.sqrt(2)/2.0)) ;
        } else if (angle == 90) {
            System.out.println("\nUndefined ((Math.sqrt(4)/2.0) / (0/2.0))");
        } else {
            System.out.println("\n\n===== ERROR =====");
            System.out.println("\nUnsupported Angle!");
            System.out.println("Special Angles Only!");
            System.out.println("Special Angles: ( 0, 15, 30, 45, 60, 75, 90 )");
        }
        return result;
    }
    
}
