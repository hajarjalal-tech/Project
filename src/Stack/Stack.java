package Stack;

public interface Stack<E> {
    public boolean isEmpty();
    public int size();
    public void push(E data);
    public E top();
    public E pop();


}