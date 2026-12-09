public class Problem1 {  
    public static void main(String[] args) {
    double paperWidth = 8.5;
    double paperHeight = 11.0;
    final double conversionFactor = 25.4;
    double newWidth = paperWidth * conversionFactor;
    double newHeight = paperHeight * conversionFactor;

    System.out.println("The dimensions in millimeters is " +
                   String.format("%.2f", newWidth) +
                   "x" + Double.toString(newHeight) + " square mm");
    }
}