//write the program to search an array in 2d matrix by the binary search ::
//remember that your firsr row last element is smaller than the next row first element ::

public class PROBLEM_6 {
    public static void main(String[] args) {
        int[][] arr = {{1,4,5},{7,8,9},{10,11,12}};
        int target =  13;
        boolean  index = index(arr,target);
        System.out.println(index);


    }
    public static boolean index(int[][] arr,int target){
        int start = 0;
        int n = arr.length;//lenght of rows ::
        int m = arr[0].length;// length of coloumb
        int end = n*m-1;//0 to length-1 ::
        while (start<=end){
            int mid = start+(end-start)/2;
            int mid_element = arr[mid/m][mid%n];// this gives us mid-element of the 2 d array ::
            if(target == mid_element){
                return true;
            } else if (target<mid_element) {
                end = mid-1;
            }else{
                start = mid+1;
            }
        }
        return false;
    }
}
