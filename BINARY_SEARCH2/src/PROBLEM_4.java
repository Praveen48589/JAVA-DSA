//write the program to find out the index of the target element in the rotated sorted array ::
//TRICK >> FIRST OF ALL WE ARE FIND OUT SORTED HALF BY COMPARE MID ELEMENT WITH END ELEMENT AND FIND THAT RANGE TARGET IS PRESENT OR NOT ::

public class PROBLEM_4 {
    public static void main(String[] args) {
        int [] arr = {3,4,5,6,1,2,};
        int target = 6;
        int index = index(arr,target);
        System.out.println(index);


    }
    public static int index(int[] arr,int target){
        int start = 0;
        int n =arr.length;
        int end = n-1;
        while (start<=end){
            int mid = start+(end-start)/2;
            if(target == arr[mid]){
                return mid;
            }else{
                if(arr[mid] < arr[n-1]){
                        if(target>arr[mid] && target>=arr[end]){
                            start = mid+1;
                        }else {
                            end = mid-1;
                        }

                }
                else{
                    if(target>=arr[start] && target <arr[mid]){
                        end = mid-1;
                    }else {
                        start = mid+1;
                    }
                }
            }
        }
        return -1;
    }
}
