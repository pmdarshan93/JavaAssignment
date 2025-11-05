import java.util.Scanner;



class Vehicle{
    double id;
    String brand;
    String model;
    double dailyRate;
    Vehicle(){
        this("TATA");
    }
    Vehicle(String brand){
        this("TATA","2019 TWS");
    }
    Vehicle(String brand,String model){
        this(brand,model,1000,Math.floor(Math.random()*1000));
    }
    Vehicle(String brand,String model,double dailyRate,double id){
        this.id=id;
        this.brand=brand;
        this.model=model;
        this.dailyRate=dailyRate;
    }
    void display(){
        System.out.println("Vehicle Id : "+id+"\t Brand : "+brand+"\tModel : "+model+"\tDaily Rate : "+dailyRate);
    }
    double calculateRent(int days){
        return dailyRate*days;
    }
}



class Car extends Vehicle{
    byte seatCount;
    String fuelType;
    Car(){
        this("Tata");
    }
    Car(String name){
        this(name,"2022 SUV");
    }
    Car(String name,String model){
        this(name,model,Math.floor(Math.random()*1000));
    }
    Car(String name,String model,double id){
        this(name,model,id,1000);
    }
    Car(String name,String model,double id,double dailyRent){
        this(name,model,id,dailyRent,(byte)4);
    }
    Car(String name,String model,double id,double dailyRent,byte seatCount){
        this(name,model,id,dailyRent,seatCount,"Diesel");
    }
    Car(String name,String model,double dailyRent,double id,byte seatCount,String fuelType){
        super(name,model,dailyRent,id);
        this.seatCount=seatCount;
        this.fuelType=fuelType;
    }
    double calculateRent(int days){
        return days>5? (dailyRate*days)+500:dailyRate*days;
    }
    void display(){
        super.display();
        System.out.println("Seat Count : "+seatCount+"\t Fuel Type : "+fuelType);
    }
}


class Bike extends Vehicle{
    int engineCC;
    Bike(){
        this("Hero");
    }
    Bike(String brand){
        this(brand,"Passion Pro");
    }
    Bike(String brand,String model){
        this(brand,model,Math.floor(Math.random()*1000));
    }
    Bike(String brand,String model,double id){
        this(brand,model,id,500);
    }
    Bike(String brand,String model,double id,double dailyRate){
        this(brand,model,id,500,150);
    }
    Bike(String brand,String model,double dailyRent,double id,int cc){
        super(brand,model,dailyRent,id);
        this.engineCC=cc;
    }
    double calculateRent(int days){
        return days>3?(200+(days*dailyRate)):days*dailyRate;
    }
    void display(){
        super.display();
        System.out.println("Engine CC : "+engineCC);
    }
}


class RentalApp{
    Vehicle[] vehicles;
    int vehicleCount;
    RentalApp(){
        this(5);
    }
    RentalApp(int count){
        vehicles=new Vehicle[count];
    }
    boolean isAvail(){
        return vehicles[vehicles.length-1]==null;
    }
    void addRentedVehicle(Car c){
        vehicles[vehicleCount++]=c;
    }
    void addRentedVehicle(Bike b){
        vehicles[vehicleCount++]=b;
    }
    void addRentedVehicle(Vehicle v){
        vehicles[vehicleCount++]=v;
    }
    void showAllRentals(){
        if(vehicles[0]!=null){
        for(int i=0;i<vehicleCount;i++){
            vehicles[i].display();
            System.out.println();
        }
        }
        else
        System.out.println("No vehicles rented");
    }
    double totalRevenue(){
        Scanner input=new Scanner(System.in);
        double revenue=0;
        if(vehicles[0]!=null){
        for(int i=0;i<vehicleCount;i++){
            vehicles[i].display();
            System.out.println("Enter the no of days rented for this vehicle");
            int days=input.nextInt();
            if(days>0){
            revenue+=vehicles[i].calculateRent(days);
            }
            else{
                System.out.println("Invalid no of days");
            }
        }
        }
        else
        System.out.println("No Vehicles Rented");
        return revenue;
    }
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the total No of vehicles");
        int count=input.nextInt();
        RentalApp zs=new RentalApp(count);
        int option=0;
        while(option!=6){
        System.out.println("1.Add Car\n2.Add Bike\n3.Add vehicle\n4.displayAll Vehicles\n5.Calculate Total Revenue\n6.Exit\nEnter the option : ");
        option=input.nextInt();
        input.nextLine();
        if(option==1){
            if(zs.isAvail()){
                System.out.println("Enter brand Name");
                String brand=input.nextLine();
                System.out.println("Enter the model Name");
                String model=input.nextLine();
                System.out.println("Enter the fuel Type");
                String type=input.nextLine();
                System.out.println("Enter the seat Count");
                byte seatCount=input.nextByte();
                System.out.println("Enter the Daily Cost");
                int dailyCost=input.nextInt();
                zs.addRentedVehicle(new Car(brand,model,dailyCost,zs.vehicleCount,seatCount,type));
                System.out.println("Vehicle added successfully");
            }
            else
            System.out.println("Vehicle Array is FUll");
        }
        else if(option==2){
            if(zs.isAvail()){
                System.out.println("Enter the brand Name");
                String brand=input.nextLine();
                System.out.println("Enter the model");
                String model=input.nextLine();
                System.out.println("Enter the daily Cost");
                int dailyCost=input.nextInt();
                System.out.println("Enter the engine cc in number");
                int cc=input.nextInt();
                zs.addRentedVehicle(new Bike(brand,model,dailyCost,zs.vehicleCount,cc));
                System.out.println("Bike added successfully");
            }
            else
            System.out.println("Vehicle array is full");
        }
        else if(option==3){
            if(zs.isAvail()){
            System.out.println("ENter the brand Name");
            String brand=input.nextLine();
            System.out.println("Enter the model Name");
            String model=input.nextLine();
            System.out.println("Enter the daily Cost");
            int dailyCost=input.nextInt();
            zs.addRentedVehicle(new Vehicle(brand,model,dailyCost,zs.vehicleCount));
            System.out.println("Vehicle added Successfully");
            }
            else
            System.out.println("Vehicle array is full");
        }
        else if(option==4){
            zs.showAllRentals();
        }
        else if(option==5){
            System.out.println("Total Revenue  = "+zs.totalRevenue());
        }
        else if(option!=6){
            System.out.println("Invalid input");
        }
        }
        System.out.println("Thank You visit again");
    }
}










