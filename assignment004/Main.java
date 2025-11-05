import java.util.Scanner;
class Main {
    public static void main(String[] args) {
     Book English=new Book();
     Scanner input=new Scanner(System.in);
      System.out.println("Enter the book name");
      String bkname=input.nextLine();
      System.out.println("Enter the author name");
      String bkauthor=input.nextLine();
      System.out.println("Enter the publisher name");
      String bkpublisher=input.nextLine();
      System.out.println("Enter the isbn number");
      int bkisbn=input.nextInt();
      English.setDetails(bkname,bkauthor,bkpublisher,bkisbn);
      System.out.println(English.getBookInfo());
    Date today=new Date();
    System.out.println("Enter today date");
    byte tdate=input.nextByte();
     System.out.println("Enter today month");
     byte tmonth=input.nextByte();
      System.out.println("Enter today year");
      i tyear=input.nextByte();
if(Date.inputValidate(tdate,tmonth,tyear)){
    today.setDate(tdate,tmonth,tyear);
    System.out.println("Today date is : "+today.getDay());
    System.out.println("durrent month is : "+today.getMonth());
    System.out.println("current year is : "+today.getYear());
    System.out.println("Today date is : "+today.getDate());
}
else{
    System.out.println("INvalid input");
}
    SavingsAccount accA=new SavingsAccount();
     SavingsAccount accB=new SavingsAccount();
    accA.balance=2000;
    accB.balance=3000;
    accA.modifyInterestRate(0.04);
    accA.calculateMonthlyInterest();
    accB.calculateMonthlyInterest();
    System.out.println("After 4% interest");
    System.out.println("Current balance of accA "+accA.balance);
    System.out.println("Current balance of accA "+accA.balance);
    accA.modifyInterestRate(0.05);
    accA.calculateMonthlyInterest();
    accB.calculateMonthlyInterest();
    System.out.println("After 5% interest");
    System.out.println("Current balance of accA "+accA.balance);
    // System.out.println("Current balance of accA "+accA.balance);
    Employee rohit=new Employee();
    rohit.setDetails("Darshan","muthaiah",40000);
    Employee hardik=new Employee();
    hardik.setDetails("hardik","pandya",100000);
    System.out.println("Annual salary of rohit : "+rohit.annualsalary());
    System.out.println("Annual salary of hardik : "+hardik.annualsalary());
    rohit.increment(0.1);
    hardik.increment(0.1);
    System.out.println("Annual salary of rohit after increment: "+rohit.annualsalary());
    System.out.println("Annual salary of hardik after increment: "+hardik.annualsalary());
    Matrix mat1=new Matrix();
    mat1.setMatrix(2,2);
    Matrix mat2=new Matrix();
    mat2.setMatrix(2,2);
    mat1.setElement(1,1,1);
    mat1.setElement(2,2,4);
    mat2.setElement(1,1,4);
    mat2.setElement(2,2,1);
    System.out.println("Matrix 1");
    mat1.print();
     System.out.println("Matrix 2");
    mat2.print();
        System.out.println("Matrix 1+2");
    mat1.addMatrix(mat2);
    }
}
class Book{
    String name;
    String author;
    String publisher;
    int isbnNo;
    void setDetails(String bkname,String bkauthor,String bkpublisher,int bkisbnNo){
        name=bkname;
        author=bkauthor;
        publisher=bkpublisher;
        isbnNo=bkisbnNo;
    }
    String getBookInfo(){
        return("Name : "+name+"\nAuthor : "+author+"\npublisher : "+publisher+"\nisbnNo : : "+isbnNo);
    }
}

class Date{
    byte day;
    byte month;
    byte year;
    void setDate(byte tday,byte tmonth,byte tyear){
        day=tday;
        month=tmonth;
        year=tyear;
    }
    byte getDay(){
        return day;
    }
    byte getMonth(){
        return month;
    }
    byte getYear(){
        return year;
    }
    String getDate(){
        return (day+"/"+month+"/"+year);
    }
    boolean inputValidate(byte tdate,byte tmonth,int tyear){
        tdate>0 && tmonth>0 && tyear>0 && tdate<32 && tmonth<13
    }
}

class SavingsAccount{
    static double annualInterest=0.1;
    double balance;
    void modifyInterestRate(double in){
        annualInterest=in;
    }
    double calculateMonthlyInterest(){
        balance+=balance*(annualInterest/12);
        return balance;
    }
}

class Employee{
    String fname;
    String lname;
    double salary;
    void setDetails(String firstn,String lastn,double salarY){
        fname=firstn;
        lname=lastn;
        salary=salarY;
    }
    double annualsalary(){
        return salary*12;
    }
    void increment(double rate){
        salary+=salary*rate;
    }
}


class Matrix {
     int rows;
     int cols;
     int[][] matrix;

     void setMatrix(int row, int col) {
          rows = row;
          cols = col;
          matrix = new int[rows][cols];
     }

     void setElement(int i, int j, int value) {
          matrix[i-1][j-1] = value;
     }

     int getRows() {
          return rows;
     }

     int getCols() {
          return cols;
     }

     void addMatrix(Matrix matB) {
          if (rows != matB.rows || cols != matB.cols) {
               System.out.println("Rows and cols of two matrix are not equaled");
          }
            else{
          for (int i = 0; i < rows; i++) {
               for (int j = 0; j < cols; j++) {
                    int sum = matrix[i][j] + matB.matrix[i][j];
                    System.out.print(sum + " ");
               }
               System.out.println();
          }
     }
     }

     void print() {
         String out="";
          for (int i = 0; i < rows; i++) {
               for (int j = 0; j < cols; j++) {
                    System.out.print(matrix[i][j] + " ");
               }
               System.out.println();
          }
     }
}





