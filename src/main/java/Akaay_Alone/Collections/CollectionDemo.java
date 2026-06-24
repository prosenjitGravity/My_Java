package Akaay_Alone.Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionDemo {
    public static void main(String[] args){
        Collection<String> collection =new ArrayList<>();
        collection.add("Hi");
        collection.add("Prosenjit");

        Collection collection1 = new ArrayList<>();
        collection1.add("1");
        collection1.add("2");
        collection1.add("3");
        collection1.add(4);

        collection1.addAll(collection);


        System.out.println(collection);
        System.out.println(collection1);
        Iterator it= collection1.iterator();
        while(it.hasNext()){
            System.out.println("iterator : "+it.next());
        }
    }
}
