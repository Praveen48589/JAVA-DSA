import java.util.ArrayList;// import arraylist
public class introduction {
    public static void main(String[] args) {

//       wrapper classes{
//           1.  a class whose object contains or wraps primitive data type ::
//           2. object of the wrapper class contains a field which store the primitive data type ::

//            example = int in integer class :: ,  string is not a primitive data type ::

//        }
//        wrapper_class_example {
//            Integer i = Integer.valueOf(45);// it is wrapper of integer value store in the i ::
//            System.out.println(i);
//            Float first = Float.valueOf(67.467f);// it is wrapper class of the float ::
//            System.out.println(first);
//        }

//        array_list{
//            just like a array with some extra functionality::
             ArrayList<Integer> l1 = new ArrayList<>(); // >>syntax of array list :: it is integer wrapper class ::

           // add the element in arraylist ::
           l1.add(2);
           l1.add(45);
           // get an element at i index ::
           //System.out.println(l1.get(1));// at index 1 , 45 present there :: , print a specific element in the array list
          // print the array list
         for(int i =0;i<l1.size();i++){
             System.out.println(l1.get(i));// it does print all element present in the l1 arraylist ::
         }
        System.out.println(l1);// >> it does print all the element of arraylist of l1 ::
//        }
        // adding value at index i in arraylist
        l1.add(1,100);//all value in the list remain same but at 1 index 100 add its ::
        //modifying the index value at index i::
        l1.set(1,89);
        System.out.println(l1);

        // remove the value from index i::
        l1.remove(1);//>> you give any index in the round braces::

        // remove element by value not index i ::
        l1.remove(Integer.valueOf(5));//>> 5 is value i want to remove , it is not a index ::
        //>> if youu print this it gives boolean output true or false because it is method ::


    }
}
