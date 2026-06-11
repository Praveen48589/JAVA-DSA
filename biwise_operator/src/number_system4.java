// write the program to find the unique element in array by using bitwise operator::
public class number_system4 {
    public static void main(String[] args) {
        int[] arr = {2,3,4,2,3,4,5,6,5};
        int check = checking(arr);
        System.out.println(check);


    }
    public static int checking(int[] arr){
        int unique = 0;
        for (int i=0;i< arr.length;i++){
            unique ^= arr[i]; // for bitwise order for same element,order of indexing does matter, it,s follow associative property
        }
        return unique;
    }
}
