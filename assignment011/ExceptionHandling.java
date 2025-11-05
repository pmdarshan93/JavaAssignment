import java.util.Scanner;
import java.lang.Exception;
import java.util.InputMismatchException;

class DivideByZero{
    void execute(){
        Scanner input=new Scanner(System.in);
        try{
        System.out.println("Enter the first number");
        int a=input.nextInt();
        System.out.println("ENter the second number");
        int b=input.nextInt();
        int result=a/b;
        System.out.println("Result : "+result);
        }
        catch(InputMismatchException e){
            System.out.println("Invalid input type");
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}


class ArrayIndexHandling{
   void execute() {
         Scanner input=new Scanner(System.in);
    try{
        int[] arr={1,2,3};
        System.out.print("Enter a number(1-3) to display the value from array : ");
        int index=input.nextInt();
        System.out.println("Value of given index in array : "+arr[index-1]);
     }
     catch(ArrayIndexOutOfBoundsException e){
        System.out.println("Enter index value is higher than the given arr's length");
    }
    catch(InputMismatchException e){
        System.out.println(e.getMessage());
    }catch(Exception e){
        System.out.println(e.getMessage());
    }
    }
   
    }


class NumberFormat{
    void execute(){
        Scanner input=new Scanner(System.in);
        try{
            System.out.println("Enter the Number : ");
            String a=input.nextLine();
            int b=Integer.parseInt(a);
            System.out.println("String "+b+" is formatted into number ");
        }
        catch(NumberFormatException e){
            System.out.println("The given String is not number only String "+e.getMessage());
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}


class FinallyBlock{
   void execute() {
        Scanner input=new Scanner(System.in);
        try{
        System.out.println("Enter your birth month");
        String[] arr={"Jan","FEb","March","Apr","May","June","Jul","aug","Sept","Oct","Nov","dec"};
        int month=input.nextInt();
        if(month>12 || month<1){
            throw new monthOutOfBoundException("Invalid Month : "+month);
        }
        System.out.println("You born on "+arr[month-1]);
        }
        catch(InputMismatchException e){
            System.out.println("Invalid input type");
        }
        catch(monthOutOfBoundException e){
            System.out.println("INvalid month number");
        }
        finally{
            input.close();
            System.out.println("Scanner closed code execution completed");
        }
    }
}

class monthOutOfBoundException extends Exception{
    monthOutOfBoundException(String message){
    super(message);
    }
}

class validAge{
    void execute(){
        Scanner input=new Scanner(System.in);
        try{
        System.out.println("Enter your age");
        int age=input.nextInt();
        if(age<18){
            throw new AgeOutOfBoundException("Your are under 18");
        }
        System.out.println("Your are "+age+" old");
        }catch(AgeOutOfBoundException e){
            System.out.println(e.getMessage());
        }
    }

}

class AgeOutOfBoundException extends Exception{
    AgeOutOfBoundException(String message){
        super(message);
    }
}
class ExceptionHandling{
    public static void main(String[] arg){
        System.out.println("------------Divide By Zero------------");
        DivideByZero e1=new DivideByZero();
        e1.execute();
        System.out.println("------------Array out of index------------");
        ArrayIndexHandling e2=new ArrayIndexHandling();
        e2.execute();
        System.out.println("------------Number formatting -----------");
        NumberFormat e3=new NumberFormat();
        e3.execute();
        System.out.println("------------Valid age-----------");
        validAge e5=new validAge();
        e5.execute();
        System.out.println("------------Multiple catch blocks------------");
         e1.execute();
        System.out.println("------------Finally Block------------");
                FinallyBlock e4=new FinallyBlock();
        e4.execute();
    }
}