import java.util.Scanner;

public class Main{
    public static void main(String args[]){
        main obj=new main();
        obj.question1();
        obj.question2();
        obj.question3();
        obj.question4();
        obj.question5();
    }
    void question1(){
        Scanner input=new Scanner(System.in);
        System.out.println("ATM");
        int balance=1000;
        System.out.println("Enter the password (1234)");
        short orgpass=1234;
        short pass=input.nextShort();
        byte attempt=1;
        while(pass!=orgpass && attempt<3){
            System.out.println("Incorrect password");
            System.out.println("Enter the password");
             pass=input.nextShort();
             attempt++;
        }
        if(pass==orgpass){
            System.out.println("Correct password");
            System.out.println("Enter the amount to be withdraw (balance 1000)");
            int withdraw=input.nextInt();
            if(withdraw<=balance){
                balance-=withdraw;
                System.out.println(withdraw+" rupees withdrawen successfully");;
                System.out.println("Current balance : "+balance);
            }
            else{
                System.out.println("Insufficient balance");
            }
        }
    }

    void question2(){
        System.out.println("Electricity Bill Calculator");
        System.out.println("Enter the unit current used");
        int unit=input.nextInt();
        double amount=0;
        while(unit>0){
       if(unit>500){
           amount+=(unit-500)*7;
           unit=500;
       }
       else if(unit<=500 && unit>300){
           amount+=(unit-300)*5;
           unit=300;
       }
       else if(unit<=300 && unit>100){
           amount+=(unit-100)*3.5;
           unit=100;
       }
       else{
           amount+=unit*2;
           unit=0;
       }
       }
       System.out.println("The Electricity biil amount is "+amount); 
    }
    void question3(){
       Scanner input=new Scanner(System.in);
        short seat=50;
        System.out.println("Welcome to ZS Cinemas");
        do{
        System.out.println(seat+" seats are available");
        System.out.println("Enter the no of seats to book");
        short in=input.nextShort();
        if(in<=seat){
            System.out.println(in+" seats booked successfully");
            seat-=in;
            System.out.println(seat+" are available");
            System.out.println("Are you want to continue booking y/n");
            char ans=input.next().charAt(0);
            if(ans=='y'||ans=='Y'){
                continue;
            }
            else{
                break;
            }
        }
        else{
            System.out.println("Only "+seat+" seats are available");
            break;
        }
        } while(true);
        System.out.println("Thank you visit again"); 
    }
    void question4(){
          Scanner input=new Scanner(System.in);
System.out.println("Files permission managing");
byte read = 4;
byte write = 2;
byte execute =1 ;
System.out.println("Enter the current permission value");
byte permission=input.nextByte();
System.out.println("You want to revoke or grant");
input.nextLine();
String in=input.nextLine().toLowerCase();
if(in.equals("grant")){
    System.out.println("Enter the permission want to be granted");
    String grant=input.nextLine();
    grant=grant.toLowerCase();
    if(grant.equals("read")){
        if((permission&read)==read){
            System.out.println("You already have read permission");
        }
        else{
            permission|=read;
            System.out.println("Read permission granted successfully");
            System.out.println("New permission Number : "+permission);
        }
    }
     else if(grant.equals("write")){
        if((permission&write)==write){
            System.out.println("You already have write permission");
        }
        else{
            permission|=write;
            System.out.println("Write permission granted successfully");
            System.out.println("New permission Number : "+permission);
        }
    }
     else if(grant.equals("execute")){
        if((permission&execute)==execute){
            System.out.println("You already have execute permission");
        }
        else{
            permission|=execute;
            System.out.println("Execute permission granted successfully");
            System.out.println("New permission Number : "+permission);
        }
    }
    else{
        System.out.println("Insufficent permission");
    }
}
else if(in.equals("revoke")){
    System.out.println("Enter the permission you want to revoke");
    String revoke=input.nextLine();
    revoke=revoke.toLowerCase();
    if(revoke.equals("read")){
        if((permission&read)==read){
          permission&=~read;
          System.out.println("Read permission revoked successfully");
          System.out.println("New permission Number : "+permission);
        }
        else{
            System.out.println("You don't have read permission");
        }
    }
     else if(revoke.equals("write")){
        if((permission&write)==write){
          permission&=~write;
          System.out.println("Write permission revoked successfully");
          System.out.println("New permission Number : "+permission);
        }
        else{
            System.out.println("You don't have Write permission");
        }
    }
     else if(revoke.equals("execute")){
        if((permission&execute)==execute){
          permission&=~execute;
          System.out.println("Execute permission revoked successfully");
          System.out.println("New permission Number : "+permission);
        }
        else{
            System.out.println("You don't have execute permission");
        }
    }
    else{
        System.out.println("Insufficient permission");
    }
}
else{
    System.out.println("Insufficient input");
}
    }
    void question5(){
     System.out.println("Date cryption");
    Scanner input=new Scanner(System.in);
    System.out.println("You want to encrypt or decrypt");
    String a=input.nextLine();
    String output="";
    if(a.equals("encrypt")){
        System.out.println("Enter the word to encrypt");
        String word=input.nextLine();
        System.out.println("Enter the key");
        byte key=input.nextByte();
        key%=26;
        for(int i=0;i<word.length();i++){
            char letter=(char)(word.charAt(i));
           if(letter<='Z' && letter>='A'){
               letter=(char)(letter+key);
               if(letter>'Z'){
            letter=(char)(64+(letter-'Z'));
               }
           }
           else if(letter<='z' && letter>='a'){
               letter=(char)(letter+key);
               if(letter>'z'){
                   letter=(char)(96+(letter-'z'));
               }
           }
           output+=letter;
        }
        System.out.println("Encrypted word : "+output);
    }
    else if(a.equals("decrypt")){
        System.out.println("Enter the word to decrypt");
        String word=input.nextLine();
        System.out.println("Enter the key");
        byte key=input.nextByte();
        key%=26;
         for(int i=0;i<word.length();i++){
            char letter=(char)word.charAt(i);
             if (letter >= 'A' && letter <= 'Z') {
                letter=(char)(letter-key);
                if(letter<'A'){
                    letter=(char)(90-(65-letter));
                }
            }
            else if (letter >= 'a' && letter <= 'z') {
               letter=(char)(letter-key);
               if(letter<'a'){
                   letter=(char)(122-(96-letter));
               }
            }
            output+=letter;
        }
        System.out.println("Decrypted word : "+output);
    }
    else{
        System.out.println("Insufficient input");
    }
    }
}