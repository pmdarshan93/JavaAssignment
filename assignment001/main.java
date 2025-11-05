import java.util.Scanner;

public class main {
public static void main(String args[]){
    main Obj=new main();
    Obj.question1();
    Obj.question2();
    Obj.question3();
    Obj.question4();
    Obj.question5();
    Obj.question6();
    Obj.question7();
    Obj.question8();
}
void question1(){
    Scanner input=new Scanner(System.in);
    System.out.println("Enter the int value");
    int a=input.nextInt();
    System.out.println("Enter the float value");
    float b=input.nextFloat();
    System.out.println("Enter the double value");
    double c=input.nextDouble();
    System.out.println("Enter the long value");
    long l=input.nextLong();
    System.out.println("Enter the byte value");
    byte d=input.nextByte();
    System.out.println("c/b (double/float) = "+c/b);
    System.out.println("b/a (float/int) = "+b/a);
    System.out.println("c/a (double/int) = "+c/a);
    System.out.println("c/a +l = "+((c/a)+l));
    System.out.println("a/d (int/byte) = "+a/d);
}

void question2(){
    Scanner input=new Scanner(System.in);
    System.out.println("Enter the N value for factorial");
 int a=input.nextInt();
    int Return=1;
   for(int b=1;b<=a;b++){
       Return*=b;
   }
   System.out.println(Return);
}

void question3(){
    Scanner input=new Scanner(System.in);
    System.out.println("Enter the value to be added as integers");
    int a=input.nextInt();
    if(a<1000 && a>0)
    System.out.println((a/100)+((a/10)%10)+(a%10));
    else
    System.out.println("Enter value between 0 and 1000");
}


void question4(){
Scanner input=new Scanner(System.in);
    System.out.println("Enter the Tamil mark");
    byte a=input.nextByte();
    System.out.println("Enter the English mark");
    byte b=input.nextByte();
    System.out.println("Enter the Maths mark");
    byte c=input.nextByte();
    System.out.println("Enter the Sciene mark");
    byte d=input.nextByte();
    System.out.println("Enter the Social mark");
    byte e=input.nextByte();
    int total=a+b+c+d+e;
    if(total>=90){
        System.out.println("Grade : A+");
    }
    else if(total>=80){
        System.out.println("Grade : A");
    }
    else if(total>=70){
        System.out.println("Grade : B");
    }
    else{
        System.out.println("Grade : C");
    }
}
    void question5(){
            System.out.println("Guess the number correctly between 1 and 20");
        Scanner input=new Scanner(System.in);
        int a=(int)((Math.random()*20)+1);
        int in;
        do{
            in=input.nextInt();
            if(in==a){
                System.out.println("Correct Number");
            }
            else{
                if(in>a){
                    System.out.println("Your prediction is high");
                }
                else{
                    System.out.println("Your predication is low");
                }
            } 
        }while (in!=a);
    }
    void question6(){
        System.out.println("Hotel Menu");
           System.out.println("1. Dosa"+"\n"+"2. Idli"+"\n"+"3. Pongal"+"\n"+"4. Exit");
           Scanner in=new Scanner(System.in);
           byte input=in.nextByte();
           switch (input){
            case 1:
            System.out.println("Dosa");
            break;
            case 2:
            System.out.println("Idli");
            break;
            case 3:
            System.out.println("Pongal");
            break;
            case 4:
            System.out.println("Exit");
            break;
            default:
            System.out.println("Invalid input");
           }
    }
    void question7(){
        System.out.println("Bank Menu");
      System.out.println("1. Deposit"+"\n"+"2. Withdraw"+"\n"+"3.Check Balance"+"\n"+"4. Exit");
           Scanner input=new Scanner(System.in);
           int balance=0;
           outer:
           do{
            byte in=input.nextByte();
            switch(in){
                case 1:
                System.out.println("Enter the amount to be deposite");
                int deposit=input.nextInt();
                balance+=deposit;
                 System.out.println("Deposite successful");
                 break;
                 case 2:
                System.out.println("Enter the amount to be withdraw");
                int withdraw=input.nextInt();
                if(balance>=withdraw){
                    balance+=withdraw;
                    System.out.println("Withdraw successful");
                }
                else{
                     System.out.println("Insufficient Balance");
                }
                 break;
                 case 3:
                System.out.println("Your balance is "+balance);
                 break;
                 case 4:
                 System.out.println("Thank you visit again");
                 break outer; 
                 default:
                 System.out.println("Invalid input");
            }
           } while (true);
    }
    void question8(){
          System.out.println("Fizz Buzz");
          for(byte a=1;a<=50;a++){
            if(a%3==0 && a%5==0){
                System.out.print("FIZZBUZZ,");
            }
            else if(a%3==0){
                System.out.print("FIZZ,");
            }
            else if(a%5==0){
                System.out.print("BUZZ,");
            }
            else{
                System.out.print(a+",");
            }
          }
          System.out.println();
    }
}
