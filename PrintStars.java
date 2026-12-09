/**
 * Provides methods to print a number of stars.
 */
public class PrintStars {

    /**
     * Prints 5 stars
     */
    public void printStars() {
        for (int i = 0; i < 5; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
   
    /**
    * Takes an integer as an input, and outputs a number of stars equal to it
    * @param number the input variable 
    */
    public void printStars(int number) {
        for (int i = 0; i < number; i++) {
            System.out.print("*");
        }
    }

    public static void main(String[] args) {
        PrintStars runner = new PrintStars();
        runner.printStars(3);
    }

}
