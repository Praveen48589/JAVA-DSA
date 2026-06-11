//write the program to sorted array ::

public class pointer1 {
    public static void main(String[] args) {
        int[] arr= {0,0,1,0,1,0,1};
        int[] result = pointer(arr);
        for(int i =0;i<result.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static int[] pointer(int[] arr){
        int zero = 0;
        for(int i =0;i< arr.length;i++){
            if(arr[i]==0){
                zero++;
            }
        }
        for(int i =0;i< arr.length;i++){
            if(i<zero){
                arr[i] = 0;
            }else{
                arr[i] = 1;
            }
        }
        return arr;

    }
}
