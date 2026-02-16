
import java.util.*;

abstract class Transportation{
    int d,cf,cr;
    Scanner s=new Scanner(System.in);
    
    public Transportation(){
        System.out.println("Enter the distance ");
        d=s.nextInt();
    }
    abstract int calculateCarbonFootprint();
}
class car extends Transportation{
    
    public int calculateCarbonFootprint(){
        System.out.println("Enter the carbon rate of the car");
        cr=s.nextInt();
        return d*cr;
    }
}


class bike extends Transportation{
    
    public int calculateCarbonFootprint(){
        System.out.println("Enter the carbon rate of the bike");
        cr=s.nextInt();
        return d*cr;
    }
}


class cycle extends Transportation{
    
    public int calculateCarbonFootprint(){
        System.out.println("Enter the carbon rate of the cycle");
        cr=s.nextInt();
        return d*cr;
    }
}
public class pract3{
    public static void main(String []args){
        int val;
        car ca=new car();
        val=ca.calculateCarbonFootprint();
        System.out.println("Car carbon footprint: " + val);
        
        bike b=new bike();
        val=b.calculateCarbonFootprint();
        System.out.println("Bike carbon footprint: " + val);
        
        cycle cy=new cycle();
        val=cy.calculateCarbonFootprint();
        System.out.println("Cycle carbon footprint: " + val);
    }
}
