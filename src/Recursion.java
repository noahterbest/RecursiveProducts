import java.util.Scanner;

public class Recursion {

    public static void main(String[] args){
        //declaration
        double[] numbers = new double[5];

        //scanner
        Scanner scanner = new Scanner(System.in);

        //get some numbers form user
        System.out.println("Please enter five numberts:");
        for (int i = 0; i < 5; i++){
            numbers[i] = scanner.nextDouble();
        }

        //calculate the product recursively
        double product = getProduct(numbers, 0);

        //results
        System.out.println("Product is: " + product);

        scanner.close();
    }

    public static double getProduct(double[] numbers, int index){
        //base case: if index reaches the end of the array, return 1 (no more multiplication)
        if (index == numbers.length){
            return 1;
        }
        // Recursive case: multiply current element with the product of the rest
        return numbers[index] * getProduct(numbers, index + 1);
    }

}
