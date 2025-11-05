import java.util.Scanner;

class Sentence{
    String line;
    int words;
    int vowels;
    String longestWord;
    Sentence(String line){
        this.line=line;
        words=wordCount();
        vowels=vowelCount();
        longestWord=longestWordFinder();
    }
    int wordCount(){
        return line.split(" ").length;
    }
    int vowelCount(){
        String[] arr=line.toLowerCase().split("");
        int vowelCount=0;
        for(String ltr:arr){
            if(ltr.equals("a") || ltr.equals("e") || ltr.equals("i") || ltr.equals("o") || ltr.equals("u")){
                vowelCount++;
            }
        }
        return vowelCount;
    }
    String longestWordFinder(){
        String out="";
        String[] arr=line.split(" ");
        for(String word:arr){
            if(word.length()>out.length()){
                out=word;
            }
        }
        return out;
    }
    void display(){
        System.out.println(" words : "+words+"\t Vowels : "+vowels+"\t Longest Word : "+longestWord);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("---------Sample-------------");
        Sentence sen=new Sentence("HI hello Vanakkam ");
        System.out.println(sen.line);
        sen.display();
        int option=0;
        while(option !=2){
            System.out.println("1.Analyse Sentence\n2.Exit");
            option=sc.nextInt();
            sc.nextLine();
            if(option==1){
                System.out.println("Enter the sentence");
                Sentence line=new Sentence(sc.nextLine());
                line.display();
            }
            else{
                System.out.println("Invalid option");
            }
        }
        System.out.println("Thank you visit again");
    }
}