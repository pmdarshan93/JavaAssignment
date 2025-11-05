import java.util.Scanner;

class ComplexNumber{
    int real;
    int imaginary;
    ComplexNumber(){
        this(1);
    }
    ComplexNumber(int real){
        this(real,real);
    }
    ComplexNumber(int real,int imaginary){
        this.real=real;
        this.imaginary=imaginary;
    }
    int getReal(){
        return real;
    }
    int getImaginary(){
        return imaginary;
    }
    void setReal(int real){
        this.real=real;
    }
    void setImaginary(int imaginary){
        this.imaginary=imaginary;
    }
    ComplexNumber addition(ComplexNumber c){
       int real=this.real+c.real;
       int imaginary=this.imaginary+c.imaginary;
       return new ComplexNumber(real,imaginary);
    }
    ComplexNumber subraction(ComplexNumber c){
       int real=this.real-c.real;
       int imaginary=this.imaginary-c.imaginary;
       return new ComplexNumber(real,imaginary);
    }
    ComplexNumber multiplication(ComplexNumber c){
        int real=((this.real*c.real)+(-(this.imaginary*c.imaginary)));
       int img=((this.imaginary+c.real)+(c.imaginary*this.real));
       return new ComplexNumber(real,imaginary);
    }
    void display(){
        if(imaginary<0){
            System.out.println(real+""+imaginary+"i");
        }
        else{
            System.out.println(real+"+"+imaginary+"i");
        }
    }
    public static void main(String []args){
        Scanner input=new Scanner(System.in);
        ComplexNumber c1=new ComplexNumber(2,5);
        System.out.println("1.getReal\n2.getImaginary\n3.setReal\n4.setImaginary\n5.addition\n6.subraction\n7.multiplication\n8.Display\n9.Exit");
        int option=1;
        while(option!=9){
            System.out.println("Enter the option");
            option=input.nextInt();
            if(option==1){
                System.out.println("The real Number is "+c1.getReal());
            }
            else if(option==2){
                System.out.println("The Imaginary Number is "+c1.getImaginary()+"i");
            }
            else if(option==3){
                System.out.println("Enter the real Number");
                int real=input.nextInt();
                c1.setReal(real);
                System.out.println("The real Number set to "+real);
            }
            else if(option==4){
                System.out.println("Enter the Imaginary Number");
                int img=input.nextInt();
                c1.setImaginary(img);
                System.out.println("The Imaginary  Number set to "+img);
            }
            else if(option==5){
                System.out.println("Enter the real number to add");
                int real=input.nextInt();
                System.out.println("Enter the imaginary Number");
                int img=input.nextInt();
                c1.addition(new ComplexNumber(real,img)).display();
            }
            else if(option==6){
                System.out.println("Enter the real number to subract");
                int real=input.nextInt();
                System.out.println("Enter the imaginary Number");
                int img=input.nextInt();
                c1.subraction(new ComplexNumber(real,img)).display();
            }
            else if(option==7){
                System.out.println("Enter the real number to multiply");
                int real=input.nextInt();
                System.out.println("Enter the imaginary number");
                int img=input.nextInt();
                c1.multiplication(new ComplexNumber(real,img)).display();
            }
            else if(option==8){
                c1.display();
            }
            else if(option==9){
                break;
            }
            else {
                System.out.println("Invalid option");
            }
            System.out.println("---------------");
        }
     System.out.println("Thank you calculate again");
    }
}