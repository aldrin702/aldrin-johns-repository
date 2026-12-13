import java.util.InputMismatchException;
import java.util.Scanner;

public class Recursion {

	//Recursive method for the number range
    public static int addRangeOfNumbers(int start, int end) {
		if (start == end) {
			return start;
		}
        return start + addRangeOfNumbers(start + 1, end);
	}

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            //Input numbers
            System.out.print("Enter Start Number: ");
            int start = sc.nextInt();

            System.out.print("Enter End Number: ");
            int end = sc.nextInt();

            //Error Catcher
            if (start < -99 || start > 99 || end < -99 || end > 99) {
                throw new IllegalArgumentException("2 digts only!");
            }

            if (start > end) {
                throw new IllegalArgumentException("Start must not be greater than end!");
            }

            int answer = addRangeOfNumbers(start, end);
            System.out.println("The sum of the numbers between " + start + " and " + end + " is: " + answer);

        } catch (InputMismatchException e) {
            System.out.println("ERROR");
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
	} finally {
        sc.close();
    }
    
}
}