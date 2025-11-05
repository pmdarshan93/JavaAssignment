import java.util.Scanner;
import java.io.*;

 class StudentFileManager{
    File file;
    void createFile(){
        File details=new File("studentDetails.txt");
        file=details;
        if(!details.exists()){
         try{ 
        details.createNewFile();
        }
        catch(IOException e){
            System.out.println("Error");
        }
        }
    }
    void addStudent(Student s){
        try{
        FileWriter writer=new FileWriter(file,true);
        writer.write(s.name+","+s.age+","+s.department+"\n");
        writer.flush();
        } catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    void display(){
        try{
        FileReader read=new FileReader(file);
        BufferedReader bf=new BufferedReader(read);
        String line=bf.readLine();
        while(line!=null){
            String[] arr=line.split(",");
            Student s=new Student(arr[0],Integer.parseInt(arr[1]),arr[2]);
            s.display();
            line=bf.readLine();
        }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
       StudentFileManager gd=new StudentFileManager();
       gd.createFile();
       int option=0;
       while(option!=3){
        System.out.println("1.Add Student\n2.Display ALL Students\n3.Exit\nEnter the option");
        option=input.nextInt();
        input.nextLine();
        if(option==1){
            System.out.println("Enter your name");
            String name=input.nextLine();
            System.out.println("Enter department");
            String department=input.nextLine();
            System.out.println("Enter your age");
            int age=input.nextInt();
            gd.addStudent(new Student(name,age,department));
        }
        if(option==2){
            gd.display();
        }
       }
    }

 }

 class Student{
    String name;
    int age;
    String department;
    Student(){
        this("Hardik");
    }
    Student(String name){
        this(name,17);
    }
    Student(String name,int age){
        this(name,age,"ZS");
    }
    Student(String name,int age,String department){
        this.name=name;
        this.age=age;
        this.department=department;
    }
    void display(){
        System.out.println("Name : "+name+"\t Age : "+age+"\t Department : "+department);
    }
 }