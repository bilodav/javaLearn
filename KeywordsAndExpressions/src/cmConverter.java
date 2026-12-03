public class cmConverter {

    public static void main(String[] args) {
        System.out.println(convertToCentimeters(2));
        System.out.println(convertToCentimeters(1,2));

    }

    public static double convertToCentimeters (int inches){
        return (double) inches * 2.54;
    }

    public static double convertToCentimeters(int feet, int inches){
        int totalInch = (feet * 12) + inches;
        return convertToCentimeters(totalInch);
    }
}
