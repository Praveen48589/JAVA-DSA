package OOP_IN_JAVA;
public class STUDENT_CLASS {// creating new data type :

    public static void fun(student x){
        System.out.println(x.name);
    }
    public static void main(String[] args) {
        student x = new student();
        x.name = "praveen tomar";
        //x.roll_no = 41;
        x.percent = 81.2;
        x.setRoll_no(41);//seeter function call :
        System.out.println(x.getRoll_no()); //access the setter function call
        //fun(x);//pass object to the function ::
        //System.out.println(x.name);//praveen tomar
        //System.out.println(x.percent+9);//90.2

        student y = new student();// they are object of the student class ::
        y.name = "sarthak";
        y.percent = 65.34;
        //y.roll_no = 51;
        //System.out.println(y.roll_no);
    }
}
