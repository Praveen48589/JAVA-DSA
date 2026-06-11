package OOP_IN_JAVA;
public class student {
    String name;
    int roll_no;
    double percent;
    static int number;
    final String school = "jsb";//final word used for fix the var value ::

    public student(String naam , int roll, double per){//constructor function
        name = naam;
        roll_no = roll;
        percent = per;
        number++;
    }

//    public int getRoll_no(){//getter function for access private var return 0 ;
//        return roll_no;
//    }
//    public void setRoll_no(int roll){ //setter ::
//        roll_no = roll;
//
//    }

//    public void setRoll_no(int roll_no){
//        this.roll_no = roll_no;    // if you want same var used in function so use this keyword
//    }
}

