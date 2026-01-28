package Stack;

import SinglyLinkedList.singlyLinkedList;

public class SlinkedStack<E> implements Stack <E> {

    singlyLinkedList<E> list=new singlyLinkedList<E>();
    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public void push(Object data) {

    }

    @Override
    public E top() {
        return null;
    }

    @Override
    public E pop() {
        return null;
    }
}
