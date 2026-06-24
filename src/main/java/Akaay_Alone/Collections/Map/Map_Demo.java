package Akaay_Alone.Collections.Map;

import java.util.HashMap;
import java.util.Map;

public class Map_Demo {
    public static void main(String[] args){
        Map<String, Integer> menu = new HashMap<>();
        menu.put("French rice",70);
        menu.put("Rools",50);
        menu.put("Burger",169);
        menu.put("noodles",80);
        menu.put("Biriyani",180);
        System.out.println(menu.size());
        System.out.println(menu);
        System.out.println(menu.containsKey("Rools"));
        System.out.println("menu "+menu.containsValue(180));


        for (Map.Entry<String,Integer> e : menu.entrySet()){
            System.out.println("{ "+e.getKey()+" : "+e.getValue()+" }");
//            System.out.println("all keys : "+e.getValue());
        }

        for(String keys : menu.keySet()){
            System.out.println(keys);
        }
        for(Integer value : menu.values()){
            System.out.println(value);
        }
    }
}
