package Practice_In_2025.Practice_LinkedList_2025;

public class Basic_LinkedList {
    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private int size = 0;

    public Basic_LinkedList(){
        this.head = null;
        this.size =0;
    }
    public  void addNode(int value){
        Node newNode = new Node(value);
        if(head == null){
            head = newNode;
        }else{
            Node currentNode = head;
            while(currentNode.next!=null){
                currentNode = currentNode.next;
            }
            currentNode.next = newNode;
        }
        size++;
    }
    public void deleteNode(){
        if(head ==null){
            System.out.println("The List Is Empty");
        }
        Node firstPosition = head.next;
        Node secondPosition = head;
        while(firstPosition.next != null){
            firstPosition =firstPosition.next;
            secondPosition = secondPosition.next;
        }
        secondPosition.next = null;
        size --;
    }
    public void printList (){
        Node printNode = head;
        while(printNode!= null){
            System.out.print("|");
            System.out.print(printNode.data);
            System.out.print("|");
            System.out.print("\uD83D\uDD17| ");
            System.out.print("-> ");

            printNode= printNode.next;
         }
        System.out.print("null");

        System.out.println();
    }
    public static void main(String [] args){
        Basic_LinkedList linkedList = new Basic_LinkedList();
        linkedList.addNode(10);
        linkedList.addNode(20);
        linkedList.addNode(30);
        linkedList.printList();
        System.out.println("The size of the LinkedList is  :  "+linkedList.size);
        linkedList.deleteNode();
        System.out.println("The size of the LinkedList is  :  "+linkedList.size);
        linkedList.addNode(50);
        linkedList.printList();
        linkedList.deleteNode();
        linkedList.printList();
        System.out.println("The size of the LinkedList is  :  "+linkedList.size);

    }
}
