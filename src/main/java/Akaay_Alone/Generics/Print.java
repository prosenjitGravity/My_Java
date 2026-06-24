package Akaay_Alone.Generics;

public class Print {
    public static void main(String[] args){
        monitor(new Integer[]{100,200,300,400,500});
        monitor(new String[]{"Hello","I'm","Prosenjit"});
        monitor(new Character[]{'G','R','A','V','I','T','Y'});
    }
    public static <T> void monitor(T[] arr){
        for(T i:arr){
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
