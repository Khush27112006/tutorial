import java.util.*;

class Number{

   static void validateMarks(int value)throws IllegalArgumentException{
     
             if(value<0 || value>100){
                 throw new IllegalArgumentException("value is Invalid");
             }
             else{
               System.out.println("value is : " + value);
             }
   
   }

   public static void main(String[] args){
   
     Scanner sc = new Scanner(System.in);
     System.out.println("enter value: ");
     int n = sc.nextInt();
     try{
        validateMarks(n);
     }
     catch(IllegalArgumentException e){
     
         System.out.println("Main exception : " + e.getMessage()); 
     }
        
   }
   
}

