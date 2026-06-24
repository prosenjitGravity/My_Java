package Akaay_Alone.Collections;

import java.util.Arrays;
import java.util.Iterator;

public class DynamicArray {
    private int capacity;
    private int currentSize;
    private  int [] arr;
    private static final int DEFAULT =5;

    public DynamicArray(){
        capacity = DEFAULT;
        arr =new int[DEFAULT];
        currentSize = 0;
    }
    public DynamicArray(int cap){
        capacity = cap;
        arr =new int[cap];
        currentSize = 0;
    }
    public static void main(String[] args){
        DynamicArray dm = new DynamicArray(5);
        System.out.println("current Size "+dm.arr.length);
        dm.add(100);
//        dm.print();
        dm.add(200);
        dm.add(300);
        dm.add(200);
        dm.add(300);
        dm.add(400);
        dm.add(500);
        dm.add(600);
        dm.add(700);
        dm.add(800);
        dm.add(900);
        dm.print();
        System.out.println("after extend the size : "+dm.arr.length);
        System.out.println("the capacity is  : "+dm.capacity);
        System.out.println("size : "+dm.size());
        System.out.println(dm.get(9));

    }

    private void add(int data){
        System.out.println("capacity : "+capacity);

        if(currentSize == capacity){
            int[] prevArr = arr;
            arr = new int[2* capacity];
            for (int i=0;i< capacity;i++){
                arr[i] = prevArr[i];
            }
            prevArr =null;
            capacity = 2*capacity;
        }
        arr[currentSize]= data;
        System.out.println("currentSize : "+currentSize);
        currentSize++;
    }

    private void print(){
//        for(int i =0;i<arr.length;i++){
//            System.out.println(arr[i]);
//        }
//        Iterator itr = Arrays.stream(arr).iterator();
//        while(itr.hasNext()){
//            System.out.println(itr.next());
//        }
        System.out.println(Arrays.toString(arr));
    }
    public  int size(){
        return currentSize;
    }
    public int getCapacity(){
        return capacity;
    }
    public int get(int index){
        return arr[index];
    }
}
