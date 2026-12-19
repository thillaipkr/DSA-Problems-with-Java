
import java.util.stream.IntStream;

class ReverseOrderArray {
    @SuppressWarnings("ImplicitArrayToString")
    public void reverseArray(int arr[]) {
        // code here
        int[] reversed =  IntStream.range(0,arr.length)
                            .map(i -> arr[arr.length-1 -i])
                                 .toArray();
      System.out.println(java.util.Arrays.toString(reversed));
    }


 public void reverseArray1(int arr[]) {
        // code here
         IntStream.range(0, arr.length / 2).forEach(i -> {
               int temp = arr[i];
               arr[i] = arr[arr.length - 1 - i];
               arr[arr.length - 1 - i] = temp;
           });
           System.out.println(java.util.Arrays.toString(arr));

    }

   
    

    public static void main(String[] args) {
        ReverseOrderArray obj = new ReverseOrderArray();
        int[] arr = {1, 2, 3, 4, 5};
      //  System.out.println("Original array: " + java.util.Arrays.toString(arr));
        obj.reverseArray(arr);
    }
}