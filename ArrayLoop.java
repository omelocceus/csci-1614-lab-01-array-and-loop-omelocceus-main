public class ArrayLoop {
    public static void main(String [] args) {
		int [] list = { 23, 45, 32, 65, 22, 99, 1 };
    
    int max = list[0]
    int min = list[0]
    int sum = 0;

        for (int i = 0; i <list.length; i++){
        int current = numbers[i];

        sum += current;

        if(current < min){
          min = current;
        }

        if(current>max){
          max = current;
        }
      }
      double average = (double) sum / list.length;

      System.out.println("maxiumum Number:" + max);
      System.out.println("Minimum Number:" + min);
      System.out.println("average:"+ average);
      System.out.println("total:" + sum);
	}
}
