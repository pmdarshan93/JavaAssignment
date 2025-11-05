import java.util.Scanner;
import java.util.ArrayList;

class Library{
    String name;
ArrayList<Book> bookList=new ArrayList<>();
void displayAllBook(){
    for(int i=0;i<bookList.size();i++){
        bookList.get(i).display();
    }
}
void add(Book b){
    bookList.add(b);
}
void searchBook(String bookName){
    for(int i=0;i<bookList.size();i++){
        if(bookList.get(i)!=null){
        if(bookList.get(i).name.equals(bookName)){
            System.out.println("Book Found : "+bookName+" written By "+bookList.get(i).author);
            break;
        }
    }
    else{
    System.out.println("Book "+bookName+" Not founded.");
    }
    }
    System.out.println("Book "+bookName+" Not founded.");

}
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    Library zoro=new Library();
    System.out.println("These are the books set in library statically ( FYI )");
    zoro.add(new Book("Ponniyin selvan","Kalki",(zoro.bookList.size()+100)));
    zoro.add(new Book("Who moved my Cheese","Clock",(zoro.bookList.size()+100)));
    zoro.add(new Book("Mangatha","Prabhu",(zoro.bookList.size()+100)));
    zoro.add(new Book("Vadachennai","Vetriamaran",(zoro.bookList.size()+100)));
    zoro.add(new Book("ONE PIECE","ELCHIRA ODA",(zoro.bookList.size()+100)));
    zoro.add(new Book("Kaithi","Lokesh",(zoro.bookList.size()+100)));
    zoro.add(new Book("Ghilli","Ajith kumar",(zoro.bookList.size()+100)));
    zoro.add(new Book("Vazhkai","Kadavul",(zoro.bookList.size()+100)));
    zoro.add(new Book("Kanthara","Risabh reddy",(zoro.bookList.size()+100)));
    zoro.add(new Book("Surya Vamsam","Sarath Kumar",(zoro.bookList.size()+100)));
    zoro.displayAllBook();
    int option=0;
    while(option!=4){
        System.out.println("1.Search Book\n2.Add Book\n3.Display ALl Book\n4.Exit");
        option=sc.nextInt();
        sc.nextLine();
        if(option==1){
            System.out.println("Enter the book name");
            String name=sc.nextLine();
            zoro.searchBook(name.toLowerCase());
        }
        else if(option==2){
            System.out.println("Enter book Name");
            String name=sc.nextLine();
            System.out.println("Enter the author Name");
            String author=sc.nextLine();
            zoro.add(new Book(name,author,(zoro.bookList.size()+100)));
        }
        else if(option==3){
            zoro.displayAllBook();
        }
        else if(option!=4){
            System.out.println("Invalid option");
        }
    }
    System.out.println("Thank you visit again");
}
}

class Book{
    String name;
    String author;
    int id;
    Book(String name,String author,int id){
        this.name=name.toLowerCase();
        this.author=author;
        this.id=id;
    }
    void display(){
        System.out.println("Book Name : "+name+"\t Author : "+author);
    }
}