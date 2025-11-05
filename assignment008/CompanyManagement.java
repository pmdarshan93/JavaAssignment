import java.util.Scanner;

class CompanyManagement{
    void displayAllEmployee(Employee[] arr){
         for(int i=0;i<arr.length;i++){
            arr[i].displayDetails();
        }
    }
    void displayAllManager(Manager[] arr){
         for(int i=0;i<arr.length;i++){
            arr[i].displayDetails();
        }
    }
    public static void main(String[] args) {
        CompanyManagement coolie=new CompanyManagement();
        Scanner input=new Scanner(System.in);
        System.out.println("-----------------------");
        Employee e1=new Employee("Kumar",1,54000);
        Employee e2=new Employee("Rajesh Kumar",32);
        Employee e3=new Employee("Rajesh",32);
        Manager m1=new Manager("Deva",005,200000,100,"Bugging");
        Manager m2=new Manager("Raja sekar",75,100000,200,"Testing");
        Employee[] earr=new Employee[]{e1,e2,e3};
        Manager[] marr=new Manager[]{m1,m2};
        System.out.println("Employee details");
        coolie.displayAllEmployee(earr);
        System.out.println("-----------------------");
        System.out.println("Manager details");
        coolie.displayAllManager(marr);
        System.out.println("-----------------------");
        m1.assignTask(e1);
        System.out.println("-----------------------");
        m1.conductMeeting(1,11);
        System.out.println("-----------------------");
        System.out.println("The annual salary of "+m1.name+" is "+m1.annualSalary());
        System.out.println("-----------------------");
    }
}


class Employee{
    String name;
    int id;
    int salary;
    static int empCount=1;
    Employee(){
        this("EMployee");
    }
    Employee(String name){
        this(name,empCount,50000);
    }
    Employee(String name,int id){
        this(name,id,50000);
    }
    Employee(String name,int id,int salary){
        this.name=name;
        this.id=id;
        this.salary=salary;
        empCount++;
    }
    void displayDetails(){
        System.out.println("Name : "+name+"\t Id : "+id+"\t Salary : "+salary);
    }
    int annualSalary(){
        return salary*12;
    }
}

class Manager extends Employee{
int teamSize;
String department;
Manager(String name,int id,int salary,int teamSize,String department){
    super(name,id,salary);
    this.teamSize=teamSize;
    this.department=department;
}
 void displayDetails(){
        super.displayDetails();
        System.out.println("Team size : "+teamSize+"\t Department : "+department);
    }
void assignTask(Employee E){
    System.out.println("Task assigned to "+E.name+" by "+name);
}
void conductMeeting(int date,int month){
    System.out.println(name+" is going to conduct a meeting on "+date+"/"+month);
}
}