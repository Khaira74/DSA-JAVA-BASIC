package collection;

import java.util.HashMap;
import java.util.Map;

public class hashmap {
    public static void main(String[] args) {
        Map<String,Integer> map=new HashMap<>();
        map.put("one",1);
        map.put("two",3); 
        System.out.println(map);

        map.put("three",1);
        map.put("two",300); // value over ridden new value assigned
        System.out.println(map);

        if(!map.containsKey("tff")){
            System.out.println("yes");
        }

    }
    
}
