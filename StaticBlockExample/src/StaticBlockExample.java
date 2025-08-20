public class StaticBlockExample {
    
    static int number;
    static String message;

    
    static {
        number = 100;
        message = "Static block initialized successfully!";
        System.out.println("Static block executed.");
    }

    
    public StaticBlockExample() {
        System.out.println("Constructor called.");
    }

    public static void main(String[] args) {
       
        StaticBlockExample obj1 = new StaticBlockExample();
        System.out.println("Number: " + number);
        System.out.println("Message: " + message);

        
        StaticBlockExample obj2 = new StaticBlockExample();
        System.out.println("Number: " + number);
        System.out.println("Message: " + message);
    }
}

