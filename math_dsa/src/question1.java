//write the program to check it is prime or not and print the list of the prime no from1 to n number ::

public class question1 {
    public static void main(String[] args) {
//        int num = 7;
//        int count = 0;
//        for(int i =1;i<=num;i++){
//            if((num%i)==0){
//                count++;
//            }
//        }
//        if(count==2){
//            System.out.println("it is prime number :");
//        }else{
//            System.out.println("it is not a prime number");
//        }


        // list of the prime number ::
        int num = 50;
        for(int i =1;i<=num;i++){
            int count = 0;
            for(int j=1;j<=i;j++){
                if((i%j==0)){
                    count++;
                }
            }
            if(count==2) {
                System.out.println(i);
            }
        }
    }
}
