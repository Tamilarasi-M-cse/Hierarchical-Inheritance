import java.util.*;
import java.util.Scanner;
import java.util.*;
import java.util.Scanner;

class vehicle{
    void types(){
        System.out.println("car");
        System.out.println("bike");
        System.out.println("bicycle");
    }
   
}
class car extends vehicle{
    void features(){
        System.out.println("4- wheels");
        System.out.println("comfortable journey");
    }
}
class bike extends vehicle{
    void Features(){
        System.out.println("2-wheels");
        System.out.println("easy-driving");
    }
    void bicycle(){
        System.out.println("2-wheels");
         System.out.println("Lower-cost");
    }
}
public class HierarchicalInheritance {
    public static void main(String[] args) {
        bike bs = new bike();
        bs.types();
        bs.Features();
        bs.Features();
        bs.bicycle();
    }
    
}
