package Akaay_Alone.Generics;

import java.util.ArrayList;

public class TypeCasting {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList();
        list.add("Hello");

        System.out.println(list);
        String value = list.get(0);
    }
}
