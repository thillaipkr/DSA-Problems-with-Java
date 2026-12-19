
import java.util.Comparator;
import java.util.OptionalInt;
import java.util.stream.IntStream;

class GetSecondLargest {
    public int getSecondLargest(int[] arr) {
        // code here
      OptionalInt opResult =   IntStream.of(arr)
                        .distinct()
                         .boxed()
                          .sorted(Comparator.reverseOrder())
                           .skip(1)
                               .mapToInt(Integer::intValue)
                                 .findFirst();
                                 
         if(opResult.isPresent()) {
             return opResult.getAsInt();
         } else {
           return -1; // Return -1 if there is no second largest element
         }     
    }

    public static void main(String[] args) {
        GetSecondLargest obj = new GetSecondLargest();
       // int[] arr = {5, 3, 9, 1, 7, 9};
       int[] arr = {9, 1, 9};
        int secondLargest = obj.getSecondLargest(arr);
        System.out.println("The second largest element is: " + secondLargest);
    }
}