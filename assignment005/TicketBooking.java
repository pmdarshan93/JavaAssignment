import java.util.Scanner;
class TicketBooking{
    public static void main(String arg[]){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the Theatre Name");
        String tName=input.nextLine();
        System.out.println("Enter the movie Name");
        String mName=input.nextLine();
        System.out.println("Enter the ticket price");
        double price=input.nextDouble();
        Theatre customer=new Theatre(tName,mName,price);
        byte option=0;
                    System.out.println("1.Display Seats \n 2. Book seat \n 3. Cancel Seat \n 4.Check availability \n 5.Show statics \n 6.Calculate revenue \n 7.exit");
        while(option!=4){
            System.out.println("Enter the no of method you want to use");
            byte userOption=input.nextByte();
            if(userOption==1){
                customer.displaySeats();
            }
            else  if(userOption==2){
                System.out.println("Enter the row  and coloumn");
                int row=input.nextInt();
                int col=input.nextInt();
                if(customer.bookSeat(row,col)){
                    System.out.println("Seat booked successfully");
                }
                else{
                    System.out.println("Ticket is already booked");
                }
                
            }
            else  if(userOption==3){
                System.out.println("Enter the row  and coloumn");
                int row=input.nextInt();
                int col=input.nextInt();
                if(customer.cancelSeat(row,col)){
                    System.out.println("Ticket cancelled successfully");
                }
                else{
                    System.out.println("Ticket is not booked yet");
                }
            }
            else  if(userOption==4){
                System.out.println("Enter the row  and coloumn");
                int row=input.nextInt();
                int col=input.nextInt();
                if(customer.checkAvailability(row,col)){
                    System.out.println("The seat is available");
                }
                else{
                    System.out.println("The seat is booked already");
                }
            }
            else  if(userOption==5){
                int bookedseat=customer.showStatistics();
                System.out.println("No of tickets booked:"+bookedseat);
                 System.out.println("No of tickets yet to book:"+(customer.totalSeats-bookedseat));
            }
            else if(userOption==6){
                System.out.println("Revenue maked : "+customer.calculateRevenue());
            }
            else if(userOption==7){
                break;
            }
            else{
                System.out.println("Invalid input");
            }
        }
        System.out.println("Thank you visit again");
    }
}

class Theatre{
String theatreName;
String movieName;
char[][] seats=new char[5][5];
double ticketPrice;
int totalSeats=25;
int bookedCount=0;
Theatre(String tName, String mName, double price){
    theatreName=tName;
    movieName=mName;
    ticketPrice=price;
    for(int i=0;i<seats.length;i++){
        for(int j=0;j<seats[i].length;j++){
            seats[i][j]='A';
        }
    }
}
void displaySeats(){
    for(int i=0;i<seats.length;i++){
        for(int j=0;j<seats[i].length;j++){
            System.out.print(seats[i][j]);
        }
        System.out.println();
    }
}
boolean bookSeat(int row, int col){
    if(seats[row-1][col-1]=='A'){
    seats[row-1][col-1]='B';
    return true;
    }
    else{
    return false;
    }
}
boolean cancelSeat(int row, int col){
    if( seats[row-1][col-1]=='B'){
    seats[row-1][col-1]='A';
    return true;
    }
    else
    return false;
}
boolean checkAvailability(int row, int col){
    if( seats[row-1][col-1]=='A'){
    return true;
    }
    else
    return false;
}
int showStatistics(){
int bookedCount=0;
 for(int i=0;i<seats.length;i++){
        for(int j=0;j<seats[i].length;j++){
           if(seats[i][j]=='B')
           bookedCount++;
        }
    }
    return bookedCount;
}
double calculateRevenue(){
int booked=showStatistics();
return booked*ticketPrice;
}
}