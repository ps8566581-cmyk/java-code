
import java.util.*;

public class Test {
    public static void main(String[] args) {

        float[] arr = {10.5f, 20.2f, 5.8f, 30.9f};

        float max = (float) Arrays.stream(arr)   // convert float[] to DoubleStream
                                  .max()          // find max value
                                  .getAsDouble(); // get result

        System.out.println("Max value is: " + max);
    }
}
