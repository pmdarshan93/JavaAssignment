import java.util.Scanner;

public class mainc{
    public static void main(String args[]){
        Scanner input=new Scanner(System.in);
        System.out.println("ATM");
        ATM customer=new ATM();
        customer.balance=1000;
        boolean islogged=customer.login();
        if(islogged){
            System.out.println("Enter the amount to withdraw (1000)");
            int amount=input.nextInt();
            customer.withdraw(amount);
            System.out.println(customer.balance);
        }
        //
        System.out.println("Electricity bill calculator");
        Bill house=new Bill();
        System.out.println("Enter the unit used");
        int unit=input.nextInt();
        double amount=house.billamount(unit);
        System.out.println("The total amount is "+amount);
        //
         System.out.println("Welcome to ZS Cinemas");
        CinemaTheatre ticketBuyer=new CinemaTheatre();
        do{
        System.out.println(ticketBuyer.seat+" seats are available");
        System.out.println("Enter the no of seats you want to book");
        int noOfSeat=input.nextInt();
        ticketBuyer.bookTicket(noOfSeat);
        System.out.println("Are you want to continue booking y/n");
        char ans=input.next().charAt(0);
        if(ans=='y'||ans=='Y'){
                continue;
            }
        else{
                break;
            }
    }while(true);
    System.out.println("Thank You Visit Again");
    //
    System.out.println("Files permission managing");
    FilePermissionManager  file=new FilePermissionManager();
    System.out.println("Enter the current permission value");
    file.permission=input.nextByte();
    if(file.permission>=0 && file.permission<8){
    System.out.println("You want to revoke or grant");
    input.nextLine();
    String in=input.nextLine().toLowerCase();
    if(in.equals("grant")){
    System.out.println("Enter the permission want to be granted");
    String grant=input.nextLine();
    grant=grant.toLowerCase();
    byte grantedvalue=file.grant(file.permission,grant);
    if(grantedvalue!=-1){
        file.permission=grantedvalue;
    }
    
    }
    else if(in.equals("revoke")){
    System.out.println("Enter the permission you want to revoke");
    String revoke=input.nextLine();
    revoke=revoke.toLowerCase();
    byte revokedvalue=file.revoke(file.permission,revoke);
        if(revokedvalue!=-1){
            file.permission=revokedvalue;
        }
    }
    else{
        System.out.println("Invalid Request");
    }
    }
    else{
        System.out.println("Invalid permission");
    }
System.out.println("Permission Number : "+file.permission);
//
System.out.println("Date cryption");
    Cryption task=new Cryption();
    System.out.println("Enter the data");
    task.data=input.nextLine();
    System.out.println("Enter the key");
    task.key=input.nextInt();
    input.nextLine();
     System.out.println("You want to encrypt or decrypt");
    String a=input.nextLine().toLowerCase();
    if(a.equals("encrypt")){
        System.out.println("Encrypted data : "+ task.encrypt(task.data,task.key));
    }
    else if(a.equals("decrypt")){
         System.out.println("Decrypted data : "+ task.decrypt(task.data,task.key));
    }
    else{
        System.out.println("Insufficient request");
    }
}
}
class ATM{
    int balance;
    static short orgpass=1234;
    public boolean login(){
          byte attempt=1;
          Scanner input=new Scanner(System.in);
        while(attempt<=3){
            System.out.println("Enter the password(1234)");
            int pass=input.nextInt();
            if(pass==orgpass){
                System.out.println("Correct password");
                return true;
            }
            System.out.println("Incorrect Password");
             attempt++;
        }
        System.out.println("You exceed the max no of attempts");
        return false;
    }
    public int withdraw(int amount){
            if(amount<=balance & amount>0){
                balance-=amount;
                System.out.println(amount+" rupees withdrawen successfully");;
                System.out.println("Current balance : "+balance);
                return balance;
            }
            else{
                System.out.println("Insufficient Entry");
                return 0;
            }
        }
    }

class Bill{
int unit=0;
public double billamount(int unit){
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
       return amount;
}
}


class CinemaTheatre{
    static int seat=50;
    void bookTicket(int noOfseats){
        if(noOfseats<=seat){
            System.out.println(noOfseats+" seats booked successfully");
            seat-=noOfseats;
            System.out.println(seat+" are available");
    }
    else{
        System.out.println("Only "+seat+" seats are available");
    }
    }
}

class FilePermissionManager{
byte read = 4;
byte write = 2;
byte execute =1;
byte permission;
byte grant(byte permission,String grant){
    if(grant.equals("read")){
        if((permission&read)==read){
            System.out.println("You already have read permission");
            return -1;
        }
        else{
            permission|=read;
            System.out.println("Read permission granted successfully");
            return permission;
        }
    }
     else if(grant.equals("write")){
        if((permission&write)==write){
            System.out.println("You already have write permission");
            return -1;
        }
        else{
            permission|=write;
            System.out.println("Write permission granted successfully");
            return permission;
        }
    }
     else if(grant.equals("execute")){
        if((permission&execute)==execute){
            System.out.println("You already have execute permission");
            return -1;
        }
        else{
            permission|=execute;
            System.out.println("Execute permission granted successfully");
            return permission;
        }
    }
    else{
        System.out.println("Insufficent permission");
        return -1;
    }
}
byte revoke(byte permission,String revoke){
    if(revoke.equals("read")){
        if((permission&read)==read){
          permission&=~read;
          System.out.println("Read permission revoked successfully");
          return permission;
        }
        else{
            System.out.println("You don't have read permission");
            return -1;
        }
    }
     else if(revoke.equals("write")){
        if((permission&write)==write){
          permission&=~write;
          System.out.println("Write permission revoked successfully");
          return permission;
        }
        else{
            System.out.println("You don't have Write permission");
            return -1;
        }
    }
     else if(revoke.equals("execute")){
        if((permission&execute)==execute){
          permission&=~execute;
          System.out.println("Execute permission revoked successfully");
          return permission;
        }
        else{
            System.out.println("You don't have execute permission");
            return -1;
        }
    }
    else{
        System.out.println("Insufficient permission");
        return -1;
    }
}
}

class Cryption{
String data;
int key;
String encrypt(String word, int key){
    String output="";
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
        return output;
    }
String decrypt(String word,int key){
      key%=26;
      String output="";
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
        return output;
}
}