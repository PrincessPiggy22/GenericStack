public class TestGenericStack{
    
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
        System.out.println("Empty?: " + emptyStrStack.isEmpty());
        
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
        intStack.push(21);
        intStack.push(1);
        intStack.push(0);
        intStack.push(33);
        
        System.out.println("\nInteger Stack \n" + intStack);
        System.out.println("Peek: " + intStack.peek());
        System.out.println("Pop: " + intStack.pop());
        System.out.println("Size: " + intStack.getSize());
        System.out.println("Empty?: " + intStack.isEmpty());
        
        // empty int
        GenericStack<Integer> emptyIntStack = new GenericStack<>();
        System.out.println("\nEmpty Integer Stack \n" + emptyIntStack);
        System.out.println("Empty?: " + emptyIntStack.isEmpty());
        
        try{
          System.out.println("Pop: " + emptyIntStack.pop());
        } catch(IndexOutOfBoundsException e){
          System.out.println("That stack is empty! You can't pop from it!");
        } catch(Exception x){
          System.out.println("Something went wrong :(");
        }
        
        // Testing doubles
        GenericStack<Double> dubStack = new GenericStack<>();
        dubStack.push(6.7);
        dubStack.push(19.02);
        dubStack.push(5.1);
        
        System.out.println("\nDouble Stack \n" + dubStack);
        System.out.println("Peek: " + dubStack.peek());
        System.out.println("Pop: " + dubStack.pop());
        System.out.println("Size: " + dubStack.getSize());
        System.out.println("Empty?: " + dubStack.isEmpty());
        
        // empty double
        GenericStack<Double> emptyDubStack = new GenericStack<>();
        System.out.println("\nEmpty Integer Stack \n" + emptyDubStack);
        System.out.println("Empty?: " + emptyDubStack.isEmpty());
        
        try{
          System.out.println("Pop: " + emptyDubStack.pop());
        } catch(IndexOutOfBoundsException e){
          System.out.println("That stack is empty! You can't pop from it!");
        } catch(Exception x){
          System.out.println("Something went wrong :(");
        }
    }
    
    
}
