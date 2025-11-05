import java.util.Scanner;

class UserLoginTracket{
    public static void main(String[] args){
    Scanner input=new Scanner(System.in);
    System.out.println("Enter the no of users");
    int noOfUsers=input.nextInt();
    User[] userList=new User[noOfUsers];
    for(int i=0;i<userList.length;i++){
        input.nextLine();
        System.out.println("Enter the name of user");
        String name=input.nextLine();
        System.out.println("Enter the email of user");
        String email=input.nextLine();
        System.out.println("Enter the login count");
        int logcount=input.nextInt();
        userList[i]=new User(name,email,logcount);
    }

    User.displayUsers(userList);
    int frequentUserIndex=User.findFrequentUser(userList);
    System.out.println("Most active User is : "+userList[frequentUserIndex].userName+" with "+userList[frequentUserIndex].loginCount+" logins.");
    }
}

class User{
    String userName;
    String email;
    int loginCount;
    User(String name,String userEmail,int logcount){
        userName=name;
        email=userEmail;
        loginCount=logcount;
    }
    void login(){
        loginCount++;
    }
    void displayUser(){
        System.out.println("Name : "+userName+" | "+"Email : "+email+" | "+"Login Count "+loginCount);
    }
     static void displayUsers(User[] userList){
        for(int i=0;i<userList.length;i++){
            userList[i].displayUser();
        }
    }

    static int findFrequentUser(User[] users){
        int highestLogIndex=0;
        for(int i=0;i<users.length;i++){
            if(users[i].loginCount>users[highestLogIndex].loginCount){
                highestLogIndex=i;
            }
        }
        return highestLogIndex;
    }
}