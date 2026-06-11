//we are arrange the order of the string in the increasing order ::
// IN THIS ORDER EW ARE USE SELECTION SORT ::

public class PROBLEM_3 {
    public static void main(String[] args) {
        String[] arr = {"apple","orange","popaya","guava","pamegranate"};
        find(arr);
        for(String val : arr){
            System.out.println(val);
        }
    }

    public static void find(String[] arr){
        int n = arr.length;
        for(int i =0;i<n-1;i++){
            int min_val = i;
            for(int j =i+1;j<n;j++){
                if(arr[j].compareTo(arr[min_val])<0){
                    min_val = j;
                }
            }
            String temp = arr[min_val];
            arr[min_val] = arr[i];
            arr[i] = temp;
        }

    }
}
