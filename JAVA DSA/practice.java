public class practice {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int[] brr = arr;
        brr[2] = 4;
//        for(int i =0;i<arr.length;i++){
//            System.out.println(arr[i]);
//        }
        for(int i =0;i< arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}