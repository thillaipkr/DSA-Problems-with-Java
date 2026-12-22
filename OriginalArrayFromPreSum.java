import java.util.ArrayList;
class OriginalArrayFromPreSum {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        int left = 1;
        int right = presum.length -1;
        ArrayList<Integer> intArr = new ArrayList<>(presum.length);   
        intArr.add(presum[0]);     
        while (left <= right ){
            int prevLeft = presum[left-1];
         //   int prevRight = presum[right-1];
            int lefttemp =  presum[left]-prevLeft;
           // int righttemp = presum [right] - prevRight;
             System.out.println(lefttemp);
           //   System.out.println(righttemp);
            intArr.add(left ,lefttemp);
        //    intArr.add(right,righttemp);
          
            left ++;
           // right--;
           
        }
         return intArr;
    }

    
    public static void main(String[] args) {
        OriginalArrayFromPreSum obj = new OriginalArrayFromPreSum();
        int[] presum = {5,7,10,11,18};
        ArrayList<Integer> result = obj.decodeArray(presum);
        System.out.println(result);
    }
}