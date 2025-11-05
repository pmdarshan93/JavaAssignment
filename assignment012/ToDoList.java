import java.util.Scanner;
import java.util.InputMismatchException;
import java.io.*;
import java.util.ArrayList;
class InvalidTaskCountException extends Exception{
    InvalidTaskCountException(String msg){
        super(msg);
    }
}
class ToDoApp{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Welcome to ToDo App\nEnter the No Of Tasks");
        try{
        int count=input.nextInt();
        if(count < 0){
            throw new InvalidTaskCountException("Negative Task Count can't be Possible");
        }
        ToDoList app=new ToDoList(count);
        int option=0;
        while(option!=5){
            System.out.println("1.Add Task\n2.View All Tasks\n3.View Pending Tasks\n4.Mark Task as Completed\n5.Exit\nEnter your option");
            option=input.nextInt();
            input.nextLine();
            if(option==1){
                    System.out.println("Enter the Name of task");
                    String title=input.nextLine();
                    app.addTask(new Task((app.taskCount+100),title));
                    System.out.println("Task added successfully");
            }
            else if(option==2){
                app.showAllTasks();
            }
            else if(option==3){
                app.showPendingTasks();
            }
            else if(option==4){
                app.showAllTasks();
                System.out.println("Enter the no of tasks had completed");
                int no=input.nextInt();
                app.tasks.get(no-1).markAsCompleted();
                System.out.println("Tasks marked has completed");
            }
            else if(option!=5){
                System.out.println("----Invalid option----");
            }
            System.out.println("--------------------");
        }
        app.uploadTasks();
        }
        catch (InvalidTaskCountException e){
            System.out.println(e.getMessage());
        }
        catch(InputMismatchException e){
            System.out.println("Invalid Input Type");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        finally{
            input.close();
            System.out.println("------------Thank you visit again--------------");
        }
    }
}

class Task{
    int taskId;
    String title;
    boolean isCompleted;
    Task(int taskId,String title){
        this(taskId,title,false);
    }
Task(int taskId,String title,boolean isCompleted){
    this.taskId=taskId;
    this.title=title;
    this.isCompleted=isCompleted;
}
void markAsCompleted(){
    if(isCompleted){
        System.out.println("-------------The task already completed------------------------");
    }
    else{
        isCompleted=true;
    }
}
void displayTask(){
    System.out.println("Task Id : "+taskId+"\t Title : "+title+"\t Is Completed : "+(isCompleted?"Completed ":"Pending"));
}
}

class ToDoList{
    ArrayList<Task> tasks;
    int taskCount;
    File file;
    ToDoList(){
        this(10);
    }
    ToDoList(int count){
    tasks=new ArrayList<>(count);
    createFile();
    storeDataInArray();
    }


    void createFile(){
        File taskList=new File("TaskList.txt");
        file=taskList;
        if(!file.exists()){
            try{
                file.createNewFile();
            }
            catch(IOException e){
                System.out.println(e.getMessage());
            }
        }
    }
    void storeDataInArray(){
        try{
        FileReader fr=new FileReader("TaskList.txt");
        BufferedReader br=new BufferedReader(fr);
        String line=br.readLine();
        while(line!=null){
            String[] arr=line.split(",");
            addTask(new Task(Integer.parseInt(arr[0]),arr[1],(arr[2].equals("Completed"))));
            line=br.readLine();
        }
        taskCount=tasks.size();
    fr.close();
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    void addTask(Task t){
        tasks.add(t);
        taskCount++;
    }
    void showAllTasks(){
        System.out.println("---Task List---");
        for(int i=0;i<tasks.size();i++){
        System.out.print((i+1)+". ");
        tasks.get(i).displayTask();
        }
    }
    void showPendingTasks(){
        System.out.println("---------Pending Tasks------------");
        for(int i=0;i<tasks.size();i++){
            if(!tasks.get(i).isCompleted){
                tasks.get(i).displayTask();
            }
        }
    }
    void uploadTasks(){
        try{
        FileWriter fr=new FileWriter("TaskList.txt");
        BufferedWriter br=new BufferedWriter(fr);
        for(int i=0;i<tasks.size();i++){
            Task t=tasks.get(i);
            System.out.println("--------"+t.title+" "+t.taskId+" "+t.isCompleted);
            br.write(t.taskId+","+t.title+","+t.isCompleted+"\n");
        }
        br.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
        
    }
}
