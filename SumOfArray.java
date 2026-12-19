import java.util.stream.IntStream;
class SumOfArray {
    public static int sum(int[] arr) {
        // code here
        int sum = IntStream.of(arr).sum();
        return sum;
    }
}