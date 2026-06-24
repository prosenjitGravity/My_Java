package Akaay_Alone.Collections.ArrayList;

import Akaay_Alone.Collections.Set.Book;

import java.util.Arrays;

public class ArrayObject {
    public static void main(String[] args){
        Book[] books= new Book[3];
        Book b = new Book(1,200,"c++");

        books[0] = b;
        books[1] = new Book(2,400,"Java");
        books[2] = new Book(3,100,"Python");

        System.out.println(Arrays.toString(books));
        Arrays.sort(books ,(b1,b2)->(b1.price - b2.price));
        System.out.println(Arrays.toString(books));
    }
}
