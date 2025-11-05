
class Vehicle{
    String brand;
    int speed;
    Vehicle(){
        this("Passion Pro");
    }
    Vehicle(String name){
        this(name,270);
    }
    Vehicle(int speed){
        this("Passion pro",speed);
    }
    Vehicle(String brand,int speed){
        this.brand=brand;
        this.speed=speed;
    }
    void start(){
        System.out.println(brand+"is going to start and hit "+speed+" km/hr in a blink");
    }
    void stop(){
        System.out.println(brand+" is stopped suddenly while travelling in "+speed+" km/hr speed");
    }
    public static void main(String[] args) {
        Vehicle Bike=new Vehicle();
        Bike.start();
        Bike.stop();
        System.out.println("------------------------");
        Car tata=new Car();
        tata.start();
        tata.stop();
        tata.accelerate();
        tata.applyBrake();
        System.out.println("------------------------");
        ElectricCar tesla=new ElectricCar();
        tesla.start();
        tesla.stop();
        tesla.accelerate();
        tesla.applyBrake();
        tesla.chargeBattery();
        tesla.showBatteryStatus();
    }
}

class Car extends Vehicle{
    String fuelType;
    byte doors;
    Car(){
        this("TATA");
    }
    Car(String name){
        this(name,300);
    }
    Car(int speed){
        this("TATA",speed);
    }
    Car(String name,int speed){
        this(name,speed,"Diesel");
    }
    Car(String name,int speed,String fuelType){
        this(name,speed,fuelType,(byte)2);
    }
    Car(String name,int speed,String fuelType,byte door){
     super(name,speed);
     this.fuelType=fuelType;
     this.doors=doors;
    }
    void accelerate(){
        System.out.println(brand+" is accelarating to its top speed of "+speed+" km/hr");
    }
    void applyBrake(){
        System.out.println("Brakes applied to "+brand);
    }
}

class ElectricCar extends Car{
    byte batteryLevel;
    byte chargingHours;
    ElectricCar(){
        this("TESLA");
    }
    ElectricCar(String name){
        this(name,200);
    }
    ElectricCar(String name,int speed){
        this(name,speed,"Electric");
    }
    ElectricCar(String name,int speed,String fuelType){
        this(name,speed,fuelType,(byte)2);
    }
    ElectricCar(String name,int speed,String fuelType,byte door){
        this(name,speed,fuelType,door,(byte)5);
    }
    ElectricCar(String name,int speed,String fuelType,byte door,byte batteryLevel){
        this(name,speed,fuelType,door,batteryLevel,(byte)3);
    }
    ElectricCar(String name,int speed,String fuelType,byte door,byte batteryLevel,byte chargingHours){
        super(name,speed,fuelType,door);
        this.batteryLevel=batteryLevel;
        this.chargingHours=chargingHours;
    }
    void chargeBattery(){
        System.out.println(brand+" is started to charging , remaining levels "+batteryLevel+". It will take "+chargingHours+" hours to full.");
    }
    void showBatteryStatus(){
        System.out.println("The battery level of "+brand+" is "+batteryLevel);
    }
}