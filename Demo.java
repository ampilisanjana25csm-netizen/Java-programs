public class Demo{
    static int count=0;
    Demo(){
        count ++;
    }
    void display(){
        System.out.println("Count =" +count);
    }
    
}
 class staticExample {
public static void main(String[] args){
    Demo d1 =new Demo();
    Demo d2 =new Demo();
    Demo d3 =new Demo();
 
    d1.display();
    d2.display();
    d3.display();
}
}
