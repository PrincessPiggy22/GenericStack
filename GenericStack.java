import java.util.ArrayList;

/**
 * Lab: GenericStack
 * 
 * A generic stack implementation using ArrayList.
 * Students will implement all methods.
 * 
 * @author Maddy Puryear
 */
public class GenericStack<E> {
    
    private ArrayList<E> list = new ArrayList<>();
    
    /**
     * TODO: Implement this method.
     * Hint: Add the element to the end of the list (top of stack).
     */
    public void push(E element) {
        //System.out.println("TODO: push() not implemented yet");
        list.add(element);
        
    }
    
    /**
     * TODO: Implement this method.
     * Hint: Remove and return the last element (top of stack).
     * Return type is E.
     */
    public E pop() {
        //System.out.println("TODO: pop() not implemented yet");
        E lastElement = list.get(list.size()-1);
        list.remove(list.size()-1);
        
        return lastElement;
    }
    
    /**
     * TODO: Implement this method.
     * Hint: Return the last element without removing it.
     * Return type is E.
     */
    public E peek() {
        //System.out.println("TODO: peek() not implemented yet");
        E lastElement = list.get(list.size()-1);
        return lastElement;
    }
    
    /**
     * TODO: Implement this method.
     * Hint: Return the number of elements in the stack.
     */
    public int getSize() {
        //System.out.println("TODO: getSize() not implemented yet");
       // for(int i = 0; i < ArrayList.size(); i++)
       int size = list.size();
        return size;
    }
    
    /**
     * TODO: Implement this method.
     * Hint: Return true if the stack is empty.
     */
    public boolean isEmpty() {
        //System.out.println("TODO: isEmpty() not implemented yet");
        if(list.size() > 0){
          return false;
        } else {
          return true;
        }
    }
    
    @Override
    public String toString() {
        return "Stack: " + list.toString();
    }
    
}
