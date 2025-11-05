import java.util.Scanner;
class Shopping {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("-----------Shopping Cart ---------");
        System.out.println("Enter the customer name");
        String cusName=input.nextLine();
        System.out.println("Enter the no of products you want to buy (max 5)");
        byte noOfProduct=input.nextByte();
        if(noOfProduct>0 && noOfProduct<6){
            ShoppingCart cus1=new ShoppingCart(cusName,noOfProduct);
        for(byte i=1;i<=noOfProduct;i++){
            input.nextLine();
            System.out.print("Enter the name of product "+i+" : ");
            String name=input.nextLine();
            System.out.print("Enter the price of "+name+" : ");
            int price=input.nextInt();
            System.out.print("Enter the quantity of  "+name+" : ");
            int quantity=input.nextInt();
            if(price>0 && quantity>0){
            Product item=new Product(name,price,quantity);
            cus1.addProduct(item);
            }
            else
            System.out.println("Invalid price amount or quantity");
        }
        cus1.displayBill();
        }
        else{
            System.out.println("Invalid no of products max 5");
        }
    }
}

class Product{
 String   productName;
int price;
int quantity;
Product(String inName,int inprice,int inquantity){
    productName=inName;
    price=inprice;
    quantity=inquantity;
}
int calculateItemTotal(){
    return price*quantity;
}
void displayProduct(){
    System.out.print("Name : "+productName+" | ");
    System.out.print("Price : "+price+" | ");
    System.out.print("quantity : "+quantity+" | ");
    System.out.print("Subtotal : "+calculateItemTotal());
}
}

class ShoppingCart{
  String  customerName;
Product[] product;
byte productCount;
ShoppingCart(String inName,byte inCount){
    customerName=inName;
    productCount=0;
    product=new Product[inCount];
}
 void addProduct(Product p) {
        if (productCount < product.length) {
            product[productCount] = p;
            productCount++;
        } else {
            System.out.println("Only 5 items are allowed");
        }
    }
    int calculateTotal(){
        int total=0;
        for(int i=0;i<product.length;i++){
            if(product[i]!=null)
            total+=product[i].calculateItemTotal();
        }
        return total;
    }
    double applyDiscount(double total){
        if(total>1000)
        return total*90/100;
        else
        return total;
    }
    double applyTax(double total){
        return total*5/100;
    }
    void displayBill(){
        System.out.println("----------- Bill ----------");
        System.out.println("Customer Name : "+customerName);
        for(int i=0;i<product.length;i++){
            if(product[i]!=null)
            product[i].displayProduct();
            System.out.println();
        }
        double total=calculateTotal();
        System.out.println("SUBTOTAL : "+total);
        if(total>1000){
            System.out.println("Congrats you got 10% discount");
        }
        total=applyDiscount( total);
        System.out.println("Tax 5% "+applyTax(total));
        total+=applyTax(total);
        System.out.println("Final Amount : "+total);
    }
}
