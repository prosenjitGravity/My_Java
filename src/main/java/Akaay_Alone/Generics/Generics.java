package Akaay_Alone.Generics;

class Network<T>{
    T[] arr;
    public Network(T[] arr ){
        this.arr =arr;
    }

    public void print(){
        for(T i:arr){
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
public class Generics {
    public static void main(String[] generics){
        Network<Integer> integerNetwork = new Network<>(new Integer[]{100,200,300,400,500,600});
        Network<String> stringNetwork = new Network<>(new String[]{"Atlassian","Golgman Sach","Google","J.P.Morgan Chess","Microsoft"});
        Network<Character> characterNetwork = new Network<>(new Character[]{'P','R','O','S','E','N','J','I','T','S',' ','G','R','A','V','I','T','Y'});
        integerNetwork.print();;
        stringNetwork.print();
        characterNetwork.print();
    }
}
