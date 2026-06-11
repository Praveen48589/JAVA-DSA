/*{
    WE DO A CERTAIN NUMBER OF PASSES AND IN EVERY PASS , WE COMPARE EVERY ADJACENT ELEMENT AND SWAP THEM IF THEY ARE NOT IN CORRECT ORDER ::
        }*/
public class PROBLEM_1 {
    public static void main(String[] args) {
        int[] arr = {5,7,4,3,2,1};
        int[] arr1 = find(arr);
        for(int i =0;i< arr1.length;i++){
            System.out.println(arr1[i]);
        }
    }

    public static int[] find(int[] arr){
        for(int i =0;i< arr.length-1;i++){
            for (int j = 0;j< arr.length-1;j++){
                if(arr[j]< arr[j+1]){
                    int temp  = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                }
            }
        }
        return arr;

    }
}