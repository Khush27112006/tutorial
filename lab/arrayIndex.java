import java.util.*;

class arrayIndex{

    static void validarr(int [] arr)throws RuntimeException{
    
       try{
         System.out.println(arr[7]);
       }
       catch(ArrayIndexOutOfBoundsException e){
           throw new RuntimeException("Array is out of Index:");
       }
    
    }
 
   public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
     int [] arr={1,2,3,4};
     try{
       validarr(arr);
     }
     catch(RuntimeException e){
     
        System.out.println("Main Exception: " + e.getMessage());
     }
   }
}
