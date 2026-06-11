public class question5 {
    public static void main(String[] args) {
        int[] arr = {1,5,4,6,3,4,3};
        int ans = result(arr);
        System.out.println(ans);
    }

    public static int result(int[] arr){
        for(int i =0;i<arr.length;i++){
            for(int j =i+1;j< arr.length;j++){
                if(arr[i]==arr[j]){// if you use break, loop will not terminated,
                    return arr[i]; // after the return loop will be terminated ::
                }
            }
        }
        return -1;
    }
}
