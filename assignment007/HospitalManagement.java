import java.util.Scanner;
class Hospital{
String hospitalName;
int totalBeds;
Doctor[] doctors;
Patient[] patients;
int noOfPatients;
int noOfDoctors;
Hospital(){
    this("Government");
}
Hospital(String name){
    this(name,100);
}
Hospital(int beds){
    this("Government",beds);
}
Hospital(String name,int beds){
    hospitalName=name;
    totalBeds=beds;
    patients=new Patient[beds];
}

boolean checkAvailability(){
if(noOfPatients<totalBeds ){
    return true;
}
else {
    return false;
}
}
void admitPatient(Patient p){
patients[noOfPatients++]=p;
}
boolean CheckDoctorRequirment(){
    if(noOfDoctors<doctors.length)
        return true;
    else
        return false;

}
void addDoctor(Doctor d){
    doctors[noOfDoctors++]=d;
}
void assignDoctor(Doctor d, Patient p) {
    p.assignedDoctor=d.doctorName;
    d.patientsHandled++;
}
void dischargePatient(Patient p,int index){
    noOfPatients--;
    String doctorName=p.assignedDoctor;
    patients[index-1]=null;
    for(int j=index-1;j<patients.length-1;j++){
        patients[j]=patients[j+1];
    }
    for(int i=0;i<doctors.length;i++){
        if(doctors[i].doctorName.equals(doctorName)){
            doctors[i].patientsHandled--;
    break;
        }
    }

    
}


void displayAllPatients(){
    for(int i=0;i<noOfPatients;i++){
        patients[i].displayDetails();
    }
}
void displayAllDoctors(){
     for(int i=0;i<noOfDoctors;i++){
        doctors[i].displayDoctorInfo();
    }
}
public static void main(String arg[]){
Scanner sc=new Scanner(System.in);
Hospital kavery=new Hospital("Kavery");
System.out.println("---------Kavery Hospitals Admin Page------------");
System.out.println("Enter the No of Doctors");
int noofDoc=sc.nextInt();
kavery.doctors=new Doctor[noofDoc];
int option=0;
while(option!=7){
System.out.println("1.admit Patient\n2.Add Doctor\n3.Assign Doctor\n4. dischargePatient\n5.Display patients\n6.Display Doctors\n7.Exit");
System.out.println("Enter the option");
option=sc.nextInt();
sc.nextLine();
if(option==1){
    if(kavery.checkAvailability()){
        System.out.println("Enter the name");
        String name=sc.nextLine();
        System.out.println("Enter the age");
        int age=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the diesase");
        String disease=sc.nextLine();
        System.out.println("Enter the ward No");
        String wardNo=sc.nextLine();
        kavery.admitPatient(new Patient(name,age,disease,wardNo));
        System.out.println("Patient admitted Succesfully");
    }
    else{
        System.out.println("Beds are full in the hospital");
    }
}
else if(option==2){
    System.out.println("Enter the doctor Name");
    String name=sc.nextLine();
    System.out.println("Enter the feild of specialization");
    String special=sc.nextLine();
    System.out.println("Enter the Doctor ID");
    String id=sc.nextLine();
    if(kavery.CheckDoctorRequirment()){
        kavery.addDoctor(new Doctor(name,special,id));
        System.out.println("Doctor assigned Successfully");
    }
    else{
        System.out.println("We have enough doctors");
    }
}
else if(option==3){
    kavery.displayAllPatients();
    System.out.println("Enter the patient you want to assign doctor");
    int patNo=sc.nextInt();
    kavery.displayAllDoctors();
    System.out.println("Enter the doctor you want to assign to");
    int doctNo=sc.nextInt();
    if(patNo>0 && doctNo>0 && kavery.doctors[doctNo-1]!=null && kavery.patients[patNo-1]!=null ){
    kavery.assignDoctor(kavery.doctors[doctNo-1],kavery.patients[patNo-1]);
    System.out.println("Doctor assigned Successfully");
    }
    else{
        System.out.println("Inavalid doctor or patient number");
    }
}
else if(option==4){
     kavery.displayAllPatients();
     System.out.println("Enter the patient no you want to discharge");
     int patNo=sc.nextInt();
     if(kavery.patients[patNo-1]!=null){
        kavery.dischargePatient(kavery.patients[patNo-1],patNo);
        System.out.println("Patient discharged successfully");
     }
      else{
            System.out.println("Invalid patient no");
        }
}
else if(option==5){
    kavery.displayAllPatients();
}
else if(option==6){
    kavery.displayAllDoctors();
}
else if(option==7){
    break;
}
else{
    System.out.println("Invalid option");
}
System.out.println("-------------------------------------");
}
System.out.println("Thank you come Again");
}
}

class Patient{
String name;
int age;
String disease;
String wardNo;
String assignedDoctor;
Patient(String name,int age,String disease,String wardNo){
this.name=name;
this.age=age;
this.disease=disease;
this.wardNo=wardNo;
}
void displayDetails(){
    System.out.println("Name : "+name+"\n Age : "+age+"\nDisease : "+disease+"\nWard No : "+wardNo+"\nAssigned Doctor : "+assignedDoctor);
}
void updateDisease(String newDisease){
    disease=newDisease;
}
void transferWard(String newWard){
    wardNo=newWard;
}
}

class Doctor{
    String doctorName;
String specialization;
String doctorID;
int patientsHandled;
Doctor(String doctorName,String specialization,String doctorID){
    this.doctorName=doctorName;
    this.specialization=specialization;
    this.doctorID=doctorID;
}
void displayDoctorInfo(){
    System.out.println("Doctor Name : "+doctorName+"\nSpecialization : "+specialization+"\ndoctorID : "+doctorID+"\nPatients Handled : "+patientsHandled+" patients");
}
void addPatient(){
    patientsHandled++;
}
void  removePatient(){
    patientsHandled--;
}

}