class ArrayWithAllPalindromes{
    public static boolean printAllPalindromes(int[] arr) {
        boolean allPalindromes = true;
        for (int i = 0; i < arr.length; i++) {
            if (!isPalindrome(arr[i])) {
                allPalindromes = false;
            }
        }   
         return allPalindromes;
}

   
    private static boolean isPalindrome(int num) {
        int originalNum = num;
        int reversedNum = 0;

        while (num > 0) {
            int digit = num % 10;
            reversedNum = reversedNum * 10 + digit;
            num /= 10;
        }

        return originalNum == reversedNum;
    }

    public static void main(String[] args) {
        int[] arr = {121, 131, 141, 151, 162};
        boolean result = printAllPalindromes(arr);
        System.out.println("All elements are palindromes: " + result);
    }
}
