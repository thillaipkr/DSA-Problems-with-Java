
import java.util.OptionalInt;
import java.util.stream.IntStream;

class Solution {
    public static int largest(int[] arr) {
        // code here
        int value =0;
        OptionalInt max =IntStream.of(arr).max();
        if(max.isPresent()){
            value=  max.getAsInt();
        }
    return value;
    }

    public static void main(String[] args){
    // creating integer array
        int[] input = {1,8,7,56,90};
        int result = largest(input);
        System.out.println(result);
    }
}
