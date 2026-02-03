import java.util.ArrayList;

//Compiler wouldn't let me not add a main method
// So note to future self, make a TestGenericStack file and add the main method below. 
// Make sure to also test all the things and add empty stuff 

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
    
    

    // The main method
    
    
    public static void main(String[] args) {
        // Test with Strings
        GenericStack<String> stringStack = new GenericStack<>();
        stringStack.push("Skibidi");
        stringStack.push("67");
        stringStack.push("EEEEE");
        stringStack.push("Fortnite Battlepass");
        
        System.out.println("String Stack \n" + stringStack);
        System.out.println("Peek: " + stringStack.peek());
        System.out.println("Pop: " + stringStack.pop());
        System.out.println("Size: " + stringStack.getSize());
        System.out.println("Empty?: " + stringStack.isEmpty());
        
        // empty string
        GenericStack<String> emptyStrStack = new GenericStack<>();
        System.out.println("\nEmpty String Stack \n" + emptyStrStack);
        
        try{
          
          System.out.println("Pop: " + emptyStrStack.pop());
        } catch(IndexOutOfBoundsException e){
          System.out.println("That stack is empty! You can't pop from it!");
        } catch(Exception x){
          System.out.println("Something went wrong :(");
        }
        
        
        // Test with Integers
        GenericStack<Integer> intStack = new GenericStack<>();
        intStack.push(67);
        intStack.push(20);
        intStack.push(30);
        
        System.out.println("\nInteger Stack \n" + intStack);
        System.out.println("Peek: " + intStack.peek());
        System.out.println("Pop: " + intStack.pop());
        System.out.println("Size: " + intStack.getSize());
        
        // empty string
        GenericStack<String> emptyStrStack = new GenericStack<>();
        System.out.println("\nEmpty String Stack \n" + emptyStrStack);
        
        try{
          System.out.println("Pop: " + emptyStrStack.pop());
        } catch(IndexOutOfBoundsException e){
          System.out.println("That stack is empty! You can't pop from it!");
        } catch(Exception x){
          System.out.println("Something went wrong :(");
        }
        
        GenericStack<Double> dubStack = new GenericStack<>();
        dubStack.push(6.7);
        dubStack.push(19.02);
        dubStack.push(5.1);
        
        System.out.println("\nDouble Stack \n" + dubStack);
        System.out.println("Peek: " + dubStack.peek());
        System.out.println("Pop: " + dubStack.pop());
        System.out.println("Size: " + dubStack.getSize());
    }
    
}
