public class Hostel
{
    void bookRoom(int roomNo)
     {
        System.out.println(" The room number is: " + roomNo);
    }
    void bookRoom( int roomNo, String studentName)
    {
        System.out.println(" The Student name is: " + studentName);
    }
    void bookRoom(int roomNo,String studentName,int days)
    {
        System.out.println(" No.of days is: " + days);
    }

public static void main(String[] args)
 {
    Hostel h = new Hostel();
h.bookRoom(102);
h.bookRoom( 102," SANJANA ");
h.bookRoom(102," SANJANA ", 10);

}

}