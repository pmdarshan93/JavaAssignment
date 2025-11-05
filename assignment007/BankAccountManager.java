import java.util.Scanner;

class BankAccountManager{
     Account[] users=new Account[3];
    public static void main(String[] arg){
        Scanner input=new Scanner(System.in);
        BankAccountManager sbi=new BankAccountManager();
        Account cus1=new Account("Darshan",10000,"Current");
        Account cus2=new Account("Sree",13000);
        Account cus3=new Account();
        sbi.users[0]=cus1;
        sbi.users[1]=cus2;
        sbi.users[2]=cus3;
        System.out.println("Your Account Details");
        cus1.displayAcc();
        System.out.println("1.Get account No \n2.Get Account Name\n3.Get Account Balance\n4.Credit \n5.Debit\n6.Display Account\n7.Transfer\n8.Exit");
        int option=1;
        while(option!=8){
            System.out.println("Enter the option");
            option=input.nextInt();
            if(option==1){
        System.out.println("Account Name No of Customer 1 : "+cus1.getAccountName());
            }
           else if(option==2){
        System.out.println("Account No of Darshan : "+cus1.getAccountNo());
            }
            else if(option==3){
        System.out.println("Balance :"+cus1.getBalance());
            }
            else if(option==4){
                System.out.println("Enter the amount to credit");
                int amount=input.nextInt();
        System.out.println("Crediting "+amount+" in Customer 1");
        cus1.credit(amount);
          System.out.println("Credited Successfully Current Balance : "+cus1.getBalance());
            }
            else if(option==5){
                 System.out.println("Enter the amount to debit");
            int amount=input.nextInt();
        System.out.println("Debeting "+amount+" from Customer 1");
        cus1.debit(amount);
         System.out.println("Debited successfully current Balance : "+cus1.getBalance()); 
            }
            else if(option==6){
                cus1.displayAcc();
            }
            else if(option==7){
                System.out.println("Enter the amount to transfer");
                int amount=input.nextInt();
        if(cus1.sufficientBalance(amount)){
            System.out.println("Enter the frind number");
            for(int i=1;i<sbi.users.length;i++){
                System.out.println(i+"."+sbi.users[i].name);
            }
            int number=input.nextInt();
            cus1.transfer(sbi.users[number],amount);
            System.out.println("We are transforming "+amount+" from "+cus1.name+" to "+sbi.users[number].name);
            System.out.println("Current balance of darshan : "+cus1.getBalance());
            System.out.println("Current balance of "+sbi.users[number].name+" : "+cus2.getBalance());
        }
        else{
            System.out.println("Insufficient Balance");
        }
        }
        
        else {
            System.out.println("Invalid input");
        }
        }
        System.out.println("Thank you visit again");
    }
}

class Account{
    static int noOfAccounts;
    int accountNo;
    String name;
    String accountType;
    int balance;
    Account(){
        this("customer");
    }
    Account(String name){
        this(name,0);
    }
    Account(String name,int balance){
        this(name,balance,"Saving");
    }
    Account(String name,int balance,String accountType){
        this.name=name;
        this.accountType=accountType;
        this.balance=balance;
        this.accountNo=++noOfAccounts;
    }
    void displayAcc(){
        System.out.println("Name :"+name+"\tbalance "+balance+"\taccount Number : "+accountNo+"\taccount Type : "+accountType);
    }
    int getAccountNo(){
        return this.accountNo;
    }
    String getAccountName(){
        return this.name;
    }
    int getBalance(){
        return this.balance;
    }
    void credit(int amount){
        this.balance+=amount;
    }
    void debit(int amount){
        this.balance-=amount;
    }
    boolean sufficientBalance(int amount){
        if(this.balance>=amount){
            return true;
        }
        else {
            return false;
        }
    }
    void transfer(Account cus2,int amount){
            this.balance-=amount;
            cus2.balance+=amount;
    }
}