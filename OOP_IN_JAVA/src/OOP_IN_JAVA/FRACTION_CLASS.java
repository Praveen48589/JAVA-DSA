//WRITETHE FRACTION CLASS FOR ADD ,SUB ,MULT ETC ::

package OOP_IN_JAVA;

public class FRACTION_CLASS {
    int num1;
    int num2;
    int num3;
    public FRACTION_CLASS(int num1 , int num2){// constructor ::
        this.num1 = num1+num2;//for adding
        this.num2 = num1-num2;//for subtracting
        num3 = num1 * num2;
    }
}
