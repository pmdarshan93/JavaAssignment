import java.util.Scanner;
class Street{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the no of rooms");
        int roomCount=input.nextInt();
        Home house=new Home("Aura Pandya",roomCount);
        int option=0;
        while(option!=5){
            System.out.println("------------------");
            System.out.println("1.Add room\n2.Total Area\n3.Average area\n4.Display home\n5.Exit\nEnter the option");
            option=input.nextInt();
            if(option==1){
                input.nextLine();
                System.out.println("Enter the room Type");
                String roomType=input.nextLine();
                System.out.println("Enter the length");
                int length=input.nextInt();
                int breadth=input.nextInt();
                house.addRoom(new Room(roomType,length,breadth));
                System.out.println("Room added successfully");
            }
            else if(option==2){
                System.out.println("Total area of "+house.name+" illam is"+house.totalArea()+" sq meter");
            }
            else if(option==3){
                System.out.println("Average area of an room is "+(house.totalArea()/2)+" with "+house.roomCount+" rooms");
            }
            else if(option==4){
                house.displayHome();
            }
            else if(option==5){}
            else{
                System.out.println("Invalid input");
            }
        }
        System.out.println("Thank you visit again");
    }

}
class Home{
String name;
Room[] roomArr;
int roomCount;
Home(){
    this("Aura pandya");
}
Home(String name){
    this(name,2);
}
Home(int count){
    this("Aura pandya",count);
}
Home(String name,int roomCount){
    this.name=name;
    roomArr=new Room[roomCount];
}
void addRoom(Room r){
    roomArr[roomCount++]=r;
}
int totalArea(){
    int total=0;
    for(Room rooms:roomArr){
        if(rooms!=null)
        total+=rooms.area();
    }
    return total;
}
int averageArea(){
    return totalArea()/roomCount;
}
void displayHome(){
    System.out.println("Welcome to "+name+" illam");
    System.out.println("Room list");
    for(Room rooms:roomArr){
        if(rooms!=null)
        System.out.println(rooms.roomType+" With area of "+rooms.area()+"Sq meter");
    }
    System.out.println("Total area "+totalArea()+" with "+roomCount+" rooms. At an average of "+averageArea());
}
}

class Room{
    String roomType;
    int length;
    int breadth;
    Room(){
        this("Poojai arai");
    }
    Room(String type){
        this(type,50,50);
    }
    Room(int length){
        this("Poojai arai",length,length);
    }
    Room(String type,int length,int breadth){
        roomType=type;
        this.length=length;
        this.breadth=breadth;
    }
    int area(){
        return length*breadth;
    }
}