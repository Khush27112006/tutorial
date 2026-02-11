import java.util.*;


  class LowAttendanceException extends Exception{

    public LowAttendanceException(String message){
      super(message);
    }
  }
  
  class lowAttendence{
    
     public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
     System.out.println("enter percentage : ");
     int att = sc.nextInt();
     
     try{
        if(att<75){
         throw new LowAttendanceException("Attendance is less then 75");
        }
        System.out.println(att);
     }
     catch(LowAttendanceException e){
       System.out.println("Message: "+ e.getMessage());
     }
    }
 
  }
