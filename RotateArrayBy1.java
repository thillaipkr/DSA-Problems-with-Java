class RotateArrayBy1 {
    public static void rotate(int[] arr) {
        int n = arr.length;
        int lastElement = arr[n - 1];

        for (int i = n - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }

        arr[0] = lastElement;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Original array: " + java.util.Arrays.toString(arr));

        rotate(arr);
        System.out.println("Array after rotation: " + java.util.Arrays.toString(arr));
    }
}