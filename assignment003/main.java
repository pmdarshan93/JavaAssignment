import java.util.Scanner;

public class main{
    public static void main(String[] args){
        main obj=new main();
        obj.question1();
        obj.question2();
        obj.question3();
        obj.question4();
        obj.question5();
    }
    void question1(){
           System.out.println("ATM Machine");
        int a[]=new int[5];
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the amount as multiply of 100");
        int amount=input.nextInt();
        if(amount%10==0){
          for(int i=0;amount!=0;i++){
              if(amount>=500){
                  a[0]=amount/500;
                  amount%=500;
              }
              else if(amount>=100){
                  a[1]=amount/100;
                  amount%=100;
              }
              else if(amount>=50){
                  a[2]=amount/50;
                  amount%=50;
              }
              else if(amount>=20){
                  a[3]=amount/20;
                  amount%=20;
              }
              else if(amount==10){
                  a[4]=amount/10;
                  amount%=10;
              }
          }
          System.out.println("500 * "+a[0]+"\n 100 * "+a[1]+"\n 50 * "+a[2]+"\n 20 * "+a[3]+"\n 10 *"+a[4]);
        }
          else{
              System.out.println("Enter amount as multiplies of 10");
          }
    input.close();

    }
    void question2(){
            Scanner input=new Scanner(System.in);
    System.out.println("Enter the no of candidates");
    byte noofCandidates=input.nextByte();
    input.nextLine();
    String a[]=new String[noofCandidates+1];
    for(int i=0;i<noofCandidates;i++){
        System.out.println("Enter the name of "+(i+1)+" candidate");
        String name=input.nextLine();
        a[i]=name;
    }
    a[noofCandidates]="Nota";
    System.out.println("Enter the no of voters");
    int voters=input.nextInt();
    System.out.println("Candiate list");
    for(int i=0;i<a.length;i++){
        System.out.println((i+1)+". "+a[i]);
    }
    System.out.println("Voting is going to start please enter the no of candiate only");
    int[] voting=new int[a.length];
    for(int i=0;i<voters;i++){
        System.out.println("Enter the no of candidate you want to vote");
        int currentvote=input.nextInt();
        if(currentvote<a.length){
            voting[currentvote-1]++;
            System.out.println("Your vote for "+a[currentvote-1]+" registered successfully");
        }
        else{
            voting[a.length-1]++;
            System.out.println("Your vote for nota registered successfully");
        }
    }
        int temp=voting[0];
        int max=0;
        boolean flag=false;
        for(int i=1;i<voting.length;i++){
            if(voting[i]>temp){
                temp=voting[i];
                max=i;
            }
        }
        System.out.println(temp);
        for(int i=0;i<voting.length;i++){
            if(voting[i]==temp && i!=max){
                flag=true;
            }
        }
        if(flag){
            System.out.println("There is a tie among the candidates want to conduct a re election");
        }
        else{
            System.out.println("The wiiner is "+a[max]+" with "+voting[max]+ " votes");
        }
        System.out.println("Percentage of votes by candidates");
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]+" gained "+((double)voting[i]/voters*100)+" % votes.");
        }
            input.close();
    }
    void question3(){
         Scanner input=new Scanner(System.in);
   System.out.println("Welcome to ZS cinemas");
   int book=0;
   int arr[][]=new int[5][5];
   do{
       System.out.println("Enter the row of seat to book");
       byte i=input.nextByte();
       System.out.println("Enter the coloumn of seat to book in "+i+" row");
       byte j=input.nextByte();
       if(i<=5 && i>0 && j<=5 && j>0){
       if(arr[i-1][j-1]==0){
       arr[i-1][j-1]=1;
       book++;
       }
       else{
           System.out.println("That seats is booked already");
       }
       }
       else{
        System.out.println("There are only 5 rows and 5 coloumns are in our theatre");
       }
       System.out.println("If you want to continue booking y/n");
       input.nextLine();
       char ans=input.next().charAt(0);
       if(ans=='n'||ans=='N'){
           System.out.println("Thank you visit again");
           printarr(arr);
           break;
       }
       else if(ans=='y'|| ans=='Y'){
           if(book<25){
               continue;
           }
           else{
               System.out.println("Sorry Seats are filled");
              printarr(arr);
               break;
           }
       }
       else{
           System.out.println("Insufficient input");
           System.out.println("Thank you visit again");
           printarr(arr);
           break;
       }
   }while(true);
   input.close();
    }   
    static void printarr(int arr[][]){
          for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

    }
    void question4(){
        Scanner input=new Scanner(System.in);
     System.out.println("Unique number finder");
     System.out.println("Enter the length of array");
     int length=input.nextInt();
     int arr[]=new int[length];
     for(int i=0;i<length;i++){
         System.out.println("Enter the "+i+" element of array");
         int num=input.nextInt();
         arr[i]=num;
     }
     System.out.println("The unique elements in the array are");
     outer:
     for(int i=0;i<arr.length;i++){
         for(int j=0;j<arr.length;j++){
             if((arr[i]==arr[j]) && i!=j){
                 continue outer;
             }
         }
            System.out.print(arr[i]+" ");
     }
     System.out.println();
         input.close();
         }
    
    void question5(){
          Scanner input=new Scanner(System.in);
    System.out.println("Enter the no. of rows");
    byte row=input.nextByte();
    System.out.println("Enter the no. of columns");
    byte  col=input.nextByte();
    int a[][]=new int[row][col];
    int b[][]=new int[row][col];
    int c[][]=new int[row][col];
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            System.out.println("Enter "+i+" row "+j+" element of A matrix");
            int ele=input.nextInt();
            a[i][j]=ele;
        }
    }
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            System.out.println("Enter "+i+" row "+j+" element of B matrix");
            int ele=input.nextInt();
            b[i][j]=ele;
        }
    }
     for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            c[i][j]=a[i][j]+b[i][j];
        }
    }
    System.out.println("matrix A");
    printarr(a);
    System.out.println("matrix B");
    printarr(b);
    System.out.println("matrix C");
    printarr(c);
        input.close();
    }
}
