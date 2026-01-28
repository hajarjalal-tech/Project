package SinglyLinkedList;

public class main{

    public static void main(String[] args){
        singlyLinkedList<Integer> list=new singlyLinkedList<Integer>();
        list.addlast(30);
        list.addlast(20);
        list.addFirst(10);
        list.addFirst(5);
        list.removeFirst();
        list.display();


    }
}