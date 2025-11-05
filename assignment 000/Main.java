import java.util.Scanner;

class Main {
    boolean a;
    char b;
    byte c;
    int d;
    short e;
    long f;
    float g;
    double h;

    public void question1() {
        System.out.println("Question 1");// 32767
        System.out.println("Default value of Boolean is " + a);
        System.out.println("Default value of char is " + b);
        System.out.println("Default value of Byte is " + c);
        System.out.println("Default value of Short is " + d);
        System.out.println("Default value of Int is " + e);
        System.out.println("Default value of Long is " + f);
        System.out.println("Default value of Float is " + g);
        System.out.println("Default value of Double is " + h);
    }

    public void question2() {
        System.out.println("Question 2");
        byte smallest = 10;
        short smaller = smallest;
        int small = smaller;
        long large = small;
        float twodecimal = large;
        double decimal = twodecimal;
        System.out.println("Widening conversion");
        System.out.println("Byte value " + smallest);
        System.out.println("short value " + smaller);
        System.out.println("int value " + small);
        System.out.println("long value " + large);
        System.out.println("float value " + twodecimal);
        System.out.println("Double value " + decimal);
    };

    public void question2a() {
        System.out.println("narrow conversion");
        double decimal = 323.456;
        float twodecimal = (float) decimal;
        long large = (long) twodecimal;
        int small = (int) large;
        short smaller = (short) small;
        byte smallest = (byte) smaller;
        System.out.println("Byte value " + smallest);
        System.out.println("short value " + smaller);
        System.out.println("int value " + small);
        System.out.println("long value " + large);
        System.out.println("float value " + twodecimal);
        System.out.println("Double value " + decimal);
    }

    public void question3() {
        System.out.println("Question 3");
        byte a = 127;
        a += 1;
        System.out.println("The max byte value is overflowed " + a);
        a = -128;
        a -= 1;
        System.out.println("The min byte value is underflowed " + a);
        short b = 32767;
        b += 1;
        System.out.println("The max short value is overflowed " + b);
        b = -32768;
        b -= 1;
        System.out.println("The min short value is underflowed " + b);
        int c = 2147483647;
        c += 1;
        System.out.println("The max int value is overflowed " + c);
        c = -2147483648;
        c -= 1;
        System.out.println("The max int value is underflowed " + c);

    }

    public void question4() {
        System.out.println("Meter into centimeter into foot into inch");
        Scanner input = new Scanner(System.in);
        double meter = (double) input.nextInt();
        double centimeter = meter * 100;
        double foot = meter * 3.28084;
        double inch = meter * 39.3701;
        System.out.println("meter value " + meter + " m");
        System.out.println("centimeter value " + centimeter + " cm");
        System.out.println("foot value " + foot + " feet");
        System.out.println("inch value " + inch + " inches");
    };

    public void question5() {
        System.out.println("Charcode");
        char a = 'a';
        System.out.println("The charcode of a is " + (a + 1 - 1));
    };

    public void question6() {
        System.out.println("Time worked");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the timer");
        byte a = input.nextByte();
        byte b = input.nextByte();
        System.out.println(b - a);
    }

    public void question7() {
        System.out.println("Fever check");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the temp of chef ");
        double temp = input.nextInt();
        if (temp > 98) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

    public void question8() {
        System.out.println("file storage ");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the N data");
        int n = input.nextInt();
        System.out.println("Enter the no of x file");
        int xfile = input.nextInt();
        System.out.println("Enter the no of y file");
        int yfile = input.nextInt();
        if (n >= xfile + (yfile * 2)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

    public void question9() {
        System.out.println("No of burgers");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the no of bun");
        int bun = input.nextInt();
        System.out.println("Enter the no of paaty");
        int pat = input.nextInt();
        if (bun == pat) {
            System.out.println("No of burgers :" + bun);
        } else {
            if (bun > pat) {
                System.out.println("No of burgers :" + pat);
            } else {
                System.out.println("No of burgers :" + bun);
            }
        }
    }

    public void question10() {
        System.out.println("Who is Height");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter alice height");
        float alice = input.nextFloat();
        System.out.println("Enter Bob's height");
        float bob = input.nextFloat();
        if (alice > bob) {
            System.out.println("Alice is tall");
        } else {
            System.out.println("Bob is tall");
        }
    }

    public static void main(String... arg) {
        Main obj = new Main();
        obj.question1();
        obj.question2();
        obj.question2a();
        obj.question3();
        obj.question4();
        obj.question5();
        obj.question6();
        obj.question7();
        obj.question8();
        obj.question9();
        obj.question10();
    }
}