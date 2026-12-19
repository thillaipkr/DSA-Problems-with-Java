
import java.util.ArrayList;
import java.util.stream.IntStream;

class MinMaxIntArray {

    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here
        ArrayList<Integer> result = new ArrayList<>();
        int min = IntStream.of(arr).min().getAsInt();
        int max = IntStream.of(arr).max().getAsInt();
        result.add(min);
        result.add(max);
        return result;
    }

    
    public static void main(String[] args){
    // creating integer array
        int[] input = {1,8,7,56,100};
        MinMaxIntArray minMax = new MinMaxIntArray();
        ArrayList<Integer> result = minMax.getMinMax(input);
        System.out.println(result.get(0) + " " + result.get(1));
    }
}
