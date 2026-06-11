//WAP to print the factor of a number n

public class question2 {
    public static void main(String[] args) {
        int num = 20;
        for(int i =1;i<=num;i++){
            if((num%i)==0){
                System.out.println(i);
            }
        }
    }
}
