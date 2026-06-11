//write the program to find out the square root of the number target::
//if perfect square root is not found so take answer in the round figure just previous val of that have perfect square ::

public class PROBLEM_2 {
    public static void main(String[] args) {
        int target = 24;
        int square_root = root(target);
        System.out.println(square_root);
    }
    public static int root(int target){
        int start = 0;
        int end = target;//start from 0 to target it means square root is present in the range of 1 to target = 24 ::
        int ans = -1;
        while (start<=end){
            int mid = start+(end-start)/2;
            int val = mid*mid;// 16 square root is 4, it means 16 = 4*4
            if(val == target){
                return mid;
            } else if (val>target) {
                end = mid-1;
            }else{
                start = mid+1;//if square root is perfect that ok if square root is not perfect so we are store the mid value in the ans :: ans >> 4 ::
                ans = mid;
            }
        }
        return ans;
    }
}
