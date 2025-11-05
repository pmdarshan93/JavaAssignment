import java.util.Scanner;
class Calculator{
    double num1;
    double num2;
    String operation;
    Calculator(){
        this(7);
    }
    Calculator(double num){
        this(num,num,"add");
    }
    Calculator(double num1,double num2,String operation){
        this.num1=num1;
        this.num2=num2;
        this.operation=operation;
    }
    double add(){
        return num1+num2;
    }
    double subtract(){
        return num1-num2;
    }
    double multiply(){
        return num1*num2;
    }
    double divide(){
        return num1/num2;
    }
    double displayResult(){
        if(operation.equals("add")){
            System.out.println(num1+" + "+num2+" = "+add());
            return add();
        }
        else if(operation.equals("sub")){
            System.out.println(num1+" - "+num2+" = "+subtract());
            return subtract();
        }
        else if(operation.equals("Multiply")){
            System.out.println(num1+" * "+num2+" = "+multiply());
            return multiply();
        }
        else if(operation.equals("divide")){
            System.out.println(num1+" / "+num2+" = "+divide());
            return divide();
        }
        else{
            System.out.println("Invalid operation");
            return 0;
        }
    }
} 

class ScientificCalculator extends Calculator{
double result;
String mode;
ScientificCalculator(){
    this(3);
}
ScientificCalculator(double num){
this(num,num);
}
ScientificCalculator(double num1,double num2){
this(num1,num2,"add");
}
ScientificCalculator(double num1,double num2,String operation){
this(num1,num2,operation,"Degree");
}
ScientificCalculator(double num1,double num2,String operation,String mode){
    super(num1,num2,operation);
    this.mode=mode.toLowerCase();
}
double power(){
    double out=1;
    for(int i=1;i<=num2;i++){
        out*=num1;
    }
    return out;
}
double squareRoot(){
    return Math.sqrt(num1);
}
double sin(double num1){
    if(isDeg())
    return Math.sin(degToRad());
    else
    return Math.sin(num1);
}
double cos(double num1){
     if(isDeg())
    return Math.cos(degToRad());
    else
    return Math.cos(num1);
}
double tan(double num1){
    if(isDeg())
    return Math.tan(degToRad());
    else
    return Math.tan(num1);
}
double degToRad(){
    return num1*(Math.PI/180);
}
boolean isDeg(){
    return mode.equals("degree");
}
void displayScientificMenu(){
    System.out.println("1.Power of\n2.Square Root\n3.Sin\n4.Cos\n5.Tan\n6.DisplaY Result\n7.Exit");
}
}

class Phone{
public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    System.out.println("Calculator");
    Calculator cal1=new Calculator();
    cal1.displayResult();
    System.out.println("--------------------");
    System.out.println("Scientific Calculator");
    ScientificCalculator sciCal1=new ScientificCalculator(90,2);
    sciCal1.displayResult();
    int option=0;
    System.out.println("-----------------");
        while(option!=7){
        sciCal1.displayScientificMenu();
        System.out.println("Enter the option ");
        option=input.nextInt();
        System.out.println("-----------------");
        if(option==1){
            System.out.println(sciCal1.num1+" power "+sciCal1.num2+" is "+sciCal1.power());
        }
        else if(option==2){
            System.out.println("Square root of "+sciCal1.num1+" is "+sciCal1.squareRoot());
        }
        else if(option==3){
                System.out.println("The sin value of "+sciCal1.num1+" is "+sciCal1.sin(sciCal1.num1));
        }
        else if(option==4){
                System.out.println("The cos value of "+sciCal1.num1+" is "+sciCal1.cos(sciCal1.num1));
        }
        else if(option==5){
                System.out.println("The tan value of "+sciCal1.num1+" is "+sciCal1.tan(sciCal1.num1));
        }
        else if(option==6){
            sciCal1.displayResult();
        }
        else if(option==7){
            System.out.println("Calculator closed successfully");
            System.out.println("-----------------");
            break;
        }
        else {
            System.out.println("Invalid option");
        }
        System.out.println("-----------------");
    }
    System.out.println("Thank you");
}
}