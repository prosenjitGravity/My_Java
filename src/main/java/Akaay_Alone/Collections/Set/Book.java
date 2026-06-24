package Akaay_Alone.Collections.Set;

import java.util.Objects;

public class Book {
    public int isbn;
    public int price;
    public String name;

    public Book(int isbn, int price, String name) {
        this.isbn = isbn;
        this.price = price;
        this.name = name;
    }

    @Override
    public String toString() {
        return "{" +
                "isbn=" + isbn +
                ", price=" + price +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public boolean equals(Object obj) {

        System.out.println("the object is  : "+obj);
        if(this == obj) {
            return true;
        }
        if(obj == null || getClass() != obj.getClass()){
            return false;
        }
         Book b= (Book) obj;
        return isbn == b.isbn;
    }
}
