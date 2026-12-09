import java.util.Arrays;
public class Week9Lab {
    int[] twos = new int[50]; // Declaring and initializing the array
    /**
     * Prints the values in the array 
     */
    public Week9Lab() {
        for (int i = 0; i < twos.length; i++) {
            twos[i] = (i+1)*2;
        }
    }
    public static void main(String[] args) {
        Week9Lab runner = new Week9Lab();
        System.out.println(Arrays.toString(runner.twos));
    }
}