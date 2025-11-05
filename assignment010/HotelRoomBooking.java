
class Hotel{
    String hotelName;
    String location;
    Room[] roomList;
    int roomCount;
    Hotel(String name,String location){
        this.hotelName=name;
        this.location=location;
    }
    boolean isAvail(){
        return roomList[roomList.length-1]==null;
    }
    void addRoom(Room r){
        roomList[roomCount++]=r;
    }
    void listAvailableRooms(){
        for(int i=0;i<roomList.size();i++){
            if(!roomList.get(i).isAvailable){
                roomList.get(i).display();
            }
        }
    }
    makeBooking(Booking booking){

    }
}



class Room{
int roomNo;
String roomType;
double price;
boolean isAvailable;
boolean isAvail(){
    return isAvailable;
}
void markAsBooked(){
isAvailable=true;
}
void markAsAvailable(){
    isAvailable=false;
}
void display(){
    System.out.println("Room No : "+roomNo+"\t Room type : "+roomType+"\t Price : "+price+"\t Is available : "+(isAvailable?"Booked":"Not booked"));
}
}


class Booking{
    int bookingId;
    Room room;
    int daysCount;
    double cost;
    Booking(int bookingId,int daysCount,double cost,Room room){
        this.bookingId=bookingId;
        this.daysCount=daysCount;
        this.room=room;
        this.cost=cost;
    }
    double calculateTotalCost(){
        return cost*daysCount;
    }
    void displayBookingDetails(){
        System.out.println("Booking id : "+bookingId+" DaysCount : "+daysCount+" Cost : "+cost);
        room.display();
    }
}
Attributes:
customerId: int
name: String
email: String
phoneNumber: String
Behaviors:
displayCustomerInfo()
Relationships: Associated with Booking

class Customer{
    
}
























