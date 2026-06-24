package Akaay_Alone.Collections.Set;

import java.util.HashSet;
import java.util.Set;

public class CustomerDemoClass {
    public static void main(String[] args){

        Set<Book> books = new HashSet<>();

        books.add(new Book(1,250,"The Complete Java Reference"));
        books.add(new Book(2,300,"quantum Physics"));
        books.add(new Book(2,300,"quantum Physics"));

        System.out.println("books : "+books.size());
        System.out.println("Books are : "+books);
    }
}
