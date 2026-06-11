//sum of the number num with alternate sign ::example __ <<num = 5 > << 1-2+3-4+5 == 3>><<alternate sign is used in this sum ::
import java.util.*;
public class problem_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number : ");
        int num = sc.nextInt();

        int sum = sum(num);
        System.out.println(sum);
    }
    public static int sum(int num) {
        if(num==0){
            return num;
        }if(num%2==0){
            return sum(num-1) - num;
        }else {
            return sum(num-1) + num;
        }
    }
}

