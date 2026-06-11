//write the program to search an array in 2d matrix by the binary search ::
//remember that your first row last element is not sorted array  the next row first element ::

public class PROBLEM_7 {
    public static void main(String[] args) {
        int[][] arr = {{1,3,5},{2,8,9},{4,11,12}};
        int target =  9;
        boolean  index = index(arr,target);
        System.out.println(index);
    }
    public static boolean index(int[][] arr,int target){
        int start = 0;
        int n = arr.length;//lenght of rows ::
        int m = arr[0].length;// length of coloumb
        int i = 0,j = m-1;
        while (i<n && j >= 0){
            if(target == arr[i][j]){
                return true;
            } else if (target<arr[i][j]) {
                j--;
            }else{
                i++;
            }
        }
        return false;
    }
}
