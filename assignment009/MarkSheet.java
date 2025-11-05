import java.util.Scanner;

class Person{
    String name;
    int age;
    Person(){
        this("Pandya");
    }
    Person(String name){
        this(name,1993);
    }
    Person(String name,int year){
        this.name=name;
        age=2025-year;
    }
    void displayPerson(){
        System.out.println("Name : "+name+"\t Age : "+age);
    }
}

class MarkList{
int subCount;
String[] subjects;
int[] marks;
MarkList(){
    this(2);
}
MarkList(int count){
    subjects=new String[count];
    marks=new int[count];
}

boolean isAvail(){
    return subjects[subjects.length-1]==null;
}
void addSubject(String sub,int mark){
    subjects[subCount++]=sub;
    addMark(subCount-1,mark);
}
void addMark(int option,int mark){
marks[option]=mark;
}
void displaySubjects(){
    if(subjects[0]!=null){
    for(int i=0;i<subCount;i++){
        System.out.println((i+1)+". "+subjects[i]);
    }
    }
    else
    System.out.println("Subject arr is empty");
}
void displayAllSubject(){
    if(subjects[0]!=null){
        for(int i=0;i<subCount;i++){
            System.out.println(subjects[i]+" : "+marks[i]);
        }
    }
    else
    System.out.println("MarkList is empty");
}
double calculateAverage(){
    double total=0;
for(int i=0;i<marks.length;i++){
total+=marks[i];
}
return total/marks.length;
}
}


class Student extends Person{
int id;
String course;
MarkList markList;
Student(String name,int year,int id,String course,int noOfSub){
    super(name,year);
    this.id=id;
    this.course=course;
    markList=new MarkList(noOfSub);
}
void displayStudentDetails(){
    super.displayPerson();
    markList.displayAllSubject();
}
}


class College{
    String clgName;
    int studentCount;
    Student[] studentArr;
    College(){
        this("Zoho");
    }
    College(String name){
        this(name,100);
    }
    College(String name,int count){
        clgName=name;
        studentArr=new Student[count];
    }
    boolean isAvail(){
        return studentArr[studentArr.length-1]==null;
    }
    void addStudent(Student s){
        studentArr[studentCount++]=s;
    }
    void displayStudentsName(){
        if(studentArr[0]!=null){
        for(int i=0;i<studentCount;i++){
            System.out.println((i+1)+". "+studentArr[i].name);
        }
        }
        else
        System.out.println("Student arr is empty");
    }
    void displayClg(){
        System.out.println("Welcome to "+clgName+" college \n\n Students List:\n");
        for(Student students:studentArr){
            if(studentArr[0]!=null){
            if(students!=null){
            students.displayStudentDetails();
            System.out.println("\n");
            }
            else{
                break;
            }
            }
            else
            System.out.println("Student Array is empty");
        }
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        College zoho=new College();
        int option=0;
        while(option!=6){
            System.out.println("1.Add Student\n2.Add subject and mark to Student\n3.Update subject mark of a student\n4.Display Student\n5.Display All Student\n6.Exit\nEnter the option");
            option=input.nextInt();
            input.nextLine();
            System.out.println("---------------------");
            if(option==1){
                if(zoho.isAvail()){
                System.out.println("Enter the name of student");
                String name=input.nextLine();
                System.out.println("Enter the course");
                String course=input.nextLine();
                System.out.println("Enter the birth year");
                int year=input.nextInt();
                System.out.println("Enter the no of subjects");
                int subCount=input.nextInt();
                zoho.addStudent(new Student(name,year,zoho.studentCount,course,subCount));
                System.out.println("Student added successfully");
                }
                else
                System.out.println("Students arr is full");
            }
            else if(option==2){
                zoho.displayStudentsName();
                System.out.println("Enter the student no you want to add subject and mark");
                int choice=input.nextInt();
                if(choice<=zoho.studentCount && choice>0){
                if(zoho.studentArr[choice-1].markList.isAvail()){
                    input.nextLine();
                    System.out.println("Enter the subject Name");
                    String sub=input.nextLine();
                    System.out.println("Enter the mark");
                    int mark=input.nextInt();
                    zoho.studentArr[choice-1].markList.addSubject(sub,mark);
                    System.out.println("Subject added successfully");
                }
                else{
                    System.out.println("Students subject arr is full");
                }
                }
                else 
                System.out.println("Invalid option");
            }
            else if(option==3){
                zoho.displayStudentsName();
                System.out.println("Enter the student no you wan to update marks");
                int choice=input.nextInt();
                if(choice>0 && choice<=zoho.studentCount){
                zoho.studentArr[choice-1].markList.displaySubjects();
                System.out.println("Enter the subject no you want to update mark");
                int subChoice=input.nextInt();
                if(subChoice>0 && subChoice<zoho.studentArr[choice-1].markList.subCount){
                    System.out.println("Enter the  mark");
                    int mark=input.nextInt();
                zoho.studentArr[choice-1].markList.marks[subChoice-1]=mark;
                }
                else{
                    System.out.println("Invalid subject option Number");
                }
                }
                else
                System.out.println("Invalid student option number");
            }
            else if(option==4){
                zoho.displayStudentsName();
                System.out.println("Enter the student no you want to display");
                int choice=input.nextInt();
                if(choice>0 && choice<=zoho.studentCount){
                    zoho.studentArr[choice-1].displayStudentDetails();
                }
                else{
                    System.out.println("Invalid option");
                }
            }
            else if(option==5){
                zoho.displayClg();
            }
            else if(option!=6){
                System.out.println("invalid option");
            }
            System.out.println("---------------------");
        }
        System.out.println("Thank you wisit again");
    }
}














