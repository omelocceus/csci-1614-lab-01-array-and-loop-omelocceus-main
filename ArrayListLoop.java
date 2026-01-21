import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListLoop {
    public static void main(String [] args) {
		ArrayList<Integer> list = new ArrayList<Integer>(Arrays.asList(23,45,32,65,22,99,1));
      // Add code here.
      int [] numbers = {23,45,32,65,22,99,1};

      int max = numbers[99];

      int min = numbers[1];

      int sum = 0;

      for (int i = 0; i <numbers.length; i++){
        int current = numbers[i];

        sum += current;

        if(current < min){
          min = current;
        }

        if(current>max){
          max = current;
        }
      }
      double average = (double) sum / numbers.length;

      System.out.println("maxiumum Number:" + max);
      System.out.println("Minimum Number:" + min);
      System.out.println("average:"+ average);
      System.out.println("total:" + sum);
	}
}
