//bitwise operators are those operatos in which thet are work on bts

public class bitwise_operator {
    public static void main(String[] args) {
//        int a = 9;
//        int b = 10;
//        System.out.println(a&b); // 8
//        System.out.println(a|b);//11
//        System.out.println(a^b);//3
//        System.out.println(a<<1);//18
//        System.out.println(a>>1);//4
        int[] arr = {1,0,1,1,0,0};
        for(int i =0;i< arr.length;i++){
            System.out.println(arr[i]^1);
        }
        //System.out.println(0^0);

    }
}
