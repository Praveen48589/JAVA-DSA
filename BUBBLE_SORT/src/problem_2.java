//in this problem we are optimize previous problem :
//in this time complexity of the code in worst case is n^2:
//but in best case time complexity will be O(N):

public class problem_2 {
    public static void main(String[] args) {
        int[] arr = {5,7,4,3,2,1};
        find(arr);
        for(int i =0;i< arr.length;i++){
            System.out.println(arr[i]);
        }
    }

    public static void find(int[] arr){
        for(int i =0;i< arr.length-1;i++) {
            boolean flag = false;
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    flag = true;

                }
            }
            if (flag == false) {//in best case if array is already sorted so why we need do more iteration and increase time complexity
                return;
            }
        }

    }
}