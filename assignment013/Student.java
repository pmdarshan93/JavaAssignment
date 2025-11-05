import java.util.Scanner;
import java.util.ArrayList;
class Student{
    String firstName;
    String lastName;
    String dept;
    String email;
    Student(){
        this("Hardik");
    }
    Student(String firstName){
        this(firstName,"Pandya");
    }
    Student(String firstName,String lastName){
        this(firstName,lastName,"AuraFarming");
    }
    Student(String firstName,String lastName,String dept){
        this.firstName=firstName;
        this.lastName=lastName;
        this.dept=dept;
        email=new EmailGenerator(firstName,lastName,dept).email;
    }
    void display(){
        System.out.println("Name : "+firstName+" "+lastName+"\t Department : "+dept+"\t Email : "+email);
    }
}

class EmailGenerator{
    String email;
    EmailGenerator(String firstName,String lastName,String dept){
        email=firstName+"."+lastName+"@"+dept+".college.com";
    }
}
class College{
    ArrayList<Student> studentList=new ArrayList<Student>();
    String name;
    College(String name){
        this.name=name;
    }
    void addStudent(Student s){
        studentList.add(s);
    }
    void displayAllStudent(){
        for(int i=0;i<studentList.size();i++){
            studentList.get(i).display();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("---------- Sample --------------");
        Student s1=new Student();
        s1.display();
        int option=0;
        College mc=new College("MC COllege");
        mc.addStudent(s1);
        while(option!=3){
            System.out.println("1.Add student\n2.Display ALl Student \n3.Exit");
            option=sc.nextInt();
            sc.nextLine();
            if(option==1){
                System.out.println("Enter the first Name");
                String firstName=sc.nextLine();
                System.out.println("Enter the last Name");
                String lastName=sc.nextLine();
                System.out.println("Enter the department");
                String dept=sc.nextLine();
                mc.addStudent(new Student(firstName,lastName,dept));
            }
            else if(option==2){
                mc.displayAllStudent();
            }
            else if(option!=3){
                System.out.println("Invalid option");
            }
        }
        System.out.println("Thank you visit again");
    }
}