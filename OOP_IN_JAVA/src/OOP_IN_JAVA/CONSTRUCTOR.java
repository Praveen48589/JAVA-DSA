package OOP_IN_JAVA;

public class CONSTRUCTOR {
    public static void main(String[] args) {
        student x = new student("praveen singh",41,81.2);
//        System.out.println(x.name);
//        System.out.println(x.roll_no);
//       System.out.println(x.percent);
        System.out.println(x.number);
        student y = new student("praveen singh",41,81.2);//without static answer is 1 and with static answer is 2 :: add previous one ::
        System.out.println(x.number);

    }
}
