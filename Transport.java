public class Transport{
 public void travel ()
 {
    System.out.println(" students are travelling by college transport. ");
 }
}
 class CollegeBus extends Transport {
public void travel()
{
    System.out.println("students are travelling by college bus");
}

 }
 class CollegeVan extends Transport{
    public void travel()
    {
        System.out.println("students are travelling by college van");
    }
 }