import java.util.Scanner;
import java.util.ArrayList;

class School{
    String name;
    ArrayList<Student> studentList=new ArrayList<Student>();
    School(String name){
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
    String searchKeyWord(String word){
        word=word.toLowerCase();
        for(int i=0;i<studentList.size();i++){
            if(studentList.get(i).feedback.message.toLowerCase().contains(word)){
                return studentList.get(i).name+" - '"+ studentList.get(i).feedback.message+"'";
            }
        }
        return "Key word not found";
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        School zs=new School("ZS");
        int option=0;
        while(option!=4){
            System.out.println("1.Add Student\n2.Display All student \n3.Search KeyWord\n4.Exit\nEnter the option");
            option=sc.nextInt();
            sc.nextLine();
            if(option==1){
                System.out.println("Enter the name : ");
                String name=sc.nextLine();
                System.out.println("Enter your Department ");
                String dept=sc.nextLine();
                System.out.println("Enter the email");
                String email=sc.nextLine();
                System.out.println("-----Use keywords like Excellent,good,bad------\nEnter you feedBack ");
                String feedback=sc.nextLine();
                System.out.println("Enter the rating 1-5");
                int rate=sc.nextInt();
                rate=rate>5?5:rate;
                System.out.println(rate);
                zs.addStudent(new Student(name,zs.studentList.size(),dept,email,feedback,rate));
                System.out.println("Student added successfully");
            }
            else if(option==2){
                zs.displayAllStudent();
            }
            else if(option==3){
                System.out.println("Enter the keyword to search");
                String word=sc.nextLine();
                System.out.println(zs.searchKeyWord(word));
            }
            else if(option!=4){
                System.out.println("Invalid option");
            }
        }
        System.out.println("Thank you visit again");
    }
}

class Student{
    String name;
    int id;
    String dept;
    String email;
    Feedback feedback;
    Student(String name,int id,String dept,String email,String msg,int rank){
        this.name=name;
        this.id=id;
        this.dept=dept;
        this.email=email;
        this.feedback=new Feedback(msg,rank);
    }
    void display(){
        System.out.println("Name : "+name+"\t Id : "+id+"\tDepartment : "+dept+"\t Email : "+email);
        feedback.display();
    } 
}

class Feedback{
    String message;
    int rank;
    String specialWord;
    Feedback(String message,int rank){
        this.message=message;
        this.rank=rank;
        this.specialWord=findSpecialWord(message);
    }
    String findSpecialWord(String sentence){
        sentence=sentence.toLowerCase();
        if(sentence.contains("excellent")){
            return "It contains Postive keyWord : Excellent ";
        }
        else if(sentence.contains("bad")){
            return "It contains Negative keyWord : bad ";
        }
        else if(sentence.contains("good")){
            return "It contains ordinary keyWord : good ";
        }
        else{
            return "It contains no keyWord";
        }
    }
    void display(){
        System.out.println("Feedback : "+message+"\nRank : "+rank+"/5 \n"+specialWord);
    }
}