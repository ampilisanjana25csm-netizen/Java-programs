public class Canteen {

    
    void placeOrder(String itemName) {
        
        System.out.println("The ordered item is: " + itemName);
    }
void placeOrder(String itemName,int quantity)
{
    
    System.out.println("The quantity is:" + quantity);
}
void placeOrder( String itemName,int quantity,String paymentMode){

    System.out.println(" The payment mode is: "+ paymentMode);
}

    public static void main(String[] args) {
        Canteen c = new Canteen();
        
        c.placeOrder( "pizza");
        c.placeOrder( "pizza",2);
        c.placeOrder("pizza",2,"UPI");
        

    }
}
