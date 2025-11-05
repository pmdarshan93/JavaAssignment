import java.util.Scanner;

class DOB{
    int date;
    int month;
    int year;
    DOB(int date,int month,int year){
        this.date=date;
        this.month=month;
        this.year=year;
    }
    String displayDob(){
        return (date+"/"+month+"/"+year);
    }
}

class Person{
    String name;
    DOB dob;
    Person(){
        this("Hardik Pandya");
    }
    Person(String name){
        this(name,11,10,1993);
    }
    Person(String name,int date,int month,int year){
        this.name=name;
        dob=new DOB(date,month,year);
    }
    void displayPerson(){
        System.out.println("Name : "+name+"\tDOB : "+dob.displayDob());
    }
}

class Professor extends Person{
    String subject;
    Professor(){
        this("Zoro");
    }
    Professor(String name){
        this(name,11,10,1993);
    }
    Professor(String name,int date,int month,int year){
        this(name,date,month,year,"Biology");
    }
    Professor(String name,int date,int month,int year,String subject){
        super(name,date,month,year);
        this.subject=subject;
    }
    void displayProfessor(){
        super.displayPerson();
        System.out.println("Subject of specialization : "+subject);
    }
}

class Department{
String deptName;
Professor[] professorArr;
int noOfProf;
Department(){
    this("Bio Technology");
}
Department(String name){
    this(name,2);
}
Department(String deptName,int noOfProf){
    this.deptName=deptName;
    professorArr=new Professor[noOfProf];
}
void addProf(Professor P){
    if(noOfProf<professorArr.length)
    professorArr[noOfProf++]=P;
    else
    System.out.println("The department had enough professors");
}
void displayAllProf(){
    System.out.println("Welcome to "+deptName+" Department\nProfessors List:");
    for(Professor professors:professorArr){
        if(professors!=null){
        professors.displayProfessor();
        System.out.println("----------------------------");
        }
    }
}
boolean isAvail(){
    if(professorArr[professorArr.length-1]==null)
    return true;
    else
    return false;
}
}

class University{
    String name;
    Department[] departmentArr;
    int deptCount;
    University(){
        this("Kamarajar University");
    }
    University(String name){
        this(name,3);
    }
    University(String name,int deptCount){
        this.name=name;
        departmentArr=new Department[deptCount];
    }
    void addDepartment(Department d){
        departmentArr[deptCount++]=d;

    }
    void displayDepartment(){
        int count=1;
        for(Department department:departmentArr){
            if(department!=null)
            System.out.println((count++)+". "+department.deptName);
        }
    }
    void displayUniversity(){
        for(Department department:departmentArr){
            if(department!=null){
                System.out.println("Department Name : "+department.deptName);
                department.displayAllProf();
            }
            
        }
    }
    boolean isAvail(){
      return  departmentArr[departmentArr.length-1]==null;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        University zs=new University("Zoho University",2);
        int option=2;
        System.out.println("Welcome to Zoho University");
        while(option!=5){
            System.out.println("1.Add department\n2.Add professor\n3.Display Department\n4.Display University\n5.Exit\nEnter your Option");
            option=input.nextInt();
            input.nextLine();
            if(option==1){
                System.out.println("-----------------------------");
                if(zs.isAvail()){
                System.out.println("Enter the department Name");
                String name=input.nextLine();
                System.out.println("Enter the no of Professors");
                int profCount=input.nextInt();
                zs.addDepartment(new Department(name,profCount));
                System.out.println("Department added successfully");
                }
                else{
                    System.out.println("University had enough departments");
                }
            }
            else if(option==2){
                zs.displayDepartment();
                System.out.println("Enter the no of department You want to add professor");
                int choice=input.nextInt();
                if(choice >0 && choice<=zs.departmentArr.length){
                    if( zs.departmentArr[choice-1].isAvail()){
                    input.nextLine();
                System.out.println("Enter the professor Name");
                String name=input.nextLine();
                System.out.println("Enter the subject of specialization");
                String subject=input.nextLine();
                System.out.println("Enter the date of birth month year");
                int date=input.nextInt();
                int month=input.nextInt();
                int year=input.nextInt();
                zs.departmentArr[choice-1].addProf(new Professor(name,date,month,year,subject));
                System.out.println("Professor added successfully");
                    }
                    else{
                        System.out.println("The department had enough professors");
                    }
                }
                else{
                    System.out.println("--------------------------\nInvalid Department no");
                }
            }
            else if(option==3){
                zs.displayDepartment();
                System.out.println("Enter the no of department to display");
                System.out.println("Enter the choice");
                int choice=input.nextInt();
                if(choice>0 && choice<=zs.departmentArr.length && zs.departmentArr[choice-1]!=null){
                    zs.departmentArr[choice-1].displayAllProf();
                }
                else{
                    System.out.println("Invalid choice");
                }
            }
            else if(option==4){
                zs.displayUniversity();
            }
            else if(option==5){}
            else{
                System.out.println("Invalid option");
            }
            System.out.println("---------------------------");
        }
        System.out.println("Thank you visit again !");
    }
}






















