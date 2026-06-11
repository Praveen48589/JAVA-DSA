import java.util.HashMap;

public class intro {
    public static void main(String[] args) {

        int[] arr = {1,2,1,6,7,6,7,1,7};

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int val : arr){
            if(!map.containsKey(val)){
                map.put(val,1 );
            }
            else{
                map.put(val, map.get(val)+1);
            }
        }

        System.out.println("key is %d and its val %d : "+ map.entrySet());

        
    }
    
}
