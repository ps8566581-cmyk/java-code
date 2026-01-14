import java.util.*;

public class Happy{
public static void main(String[] args){

        int num = 4;

        int slow = num;
        int fast = num;

        do {
            slow = sumOfSquares(slow);                 // 1 step
            fast = sumOfSquares(sumOfSquares(fast));   // 2 steps
        } while (slow != fast);

        if (slow == 1)
            System.out.println("Happy Number");
        else
            System.out.println("Not a Happy Number");
    }

    static int sumOfSquares(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        return sum;
    }
}
