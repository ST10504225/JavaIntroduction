
 
package githubproject;

//importing scanner class for input
import java.util.Scanner;


public class Githubproject {

   //Creating global variables  
    //for abstraction
    //Used for method
    //for null there is nothing stored
    
    public static String name1 = "";
    public static String age;
    
    //Creating scanner object for data entry
    public static Scanner UserInput = new Scanner(System.in);
    
    public static void main(String[] args) {
        //Calling methods 
        UserInputCode();
        PrintingMethod();
        
        System.exit(0);
     
      
   // Scanner scanner = new Scanner(system.in);
   
    
    }
    
    //Creating external method for data entry
    //this is a method
   static  void UserInputCode(){    
        System.out.println
        ("Please enter your name");
        
        //Using global variable name 
        name1 =  UserInput.next();
        
        System.out.println
        ("Please enter your age");
        
        //Using global variable name 
        age =  UserInput.next();
    
        //Local bariable
        //int MySum = 45 * 12;
    }

   static void PrintingMethod(){
       // int AddSum = MySum;
        
       System.out.println("Hi " +name1+ "! It's"
       + "great to know you live in cape town" + "Please enter your name " );
    
    }

}


