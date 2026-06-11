import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number : ");
        int n1 = sc.nextInt();
        System.out.print("enter the second number : ");
        int n2 = sc.nextInt();
        int i = 1;
        while (i<=n2){
            float mult = n1*i;
            if(mult%n2==0){
                System.out.println(mult);
                break;
            }
            i+=1;
        }


    }
}
