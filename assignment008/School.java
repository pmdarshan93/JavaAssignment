class School{
    public static void main(String[] args) {
        Teacher t1=new Teacher();
        t1.teachClass();
        System.out.println("-----------------");
        ScienceTeacher s1=new ScienceTeacher();
        s1.teachClass();
        s1.conductLab();
        System.out.println("-----------------");
        PhysicsTeacher p1=new PhysicsTeacher();
        p1.teachClass();
        p1.conductLab();
        p1.guideProject();
    }
}


class Teacher{
    String name;
    String subject;
    Teacher(){
        this("Sankar Sir");
    }
    Teacher(String name){
        this(name,"Maths");
    }
    Teacher(String name,String subject){
        this.name=name;
        this.subject=subject;
    }
    void teachClass(){
        System.out.println(name+" is teaching "+subject);
    }
}

class ScienceTeacher extends Teacher{
    String labName;
    byte labHours;
    ScienceTeacher(){
        this("Sundaresan Sir");
    }
    ScienceTeacher(String name){
        this(name,"Science");
    }
    ScienceTeacher(String name,String sub){
        this(name,sub,"Science Lab");
    }
    ScienceTeacher(String name,String sub,String labName){
        this(name,sub,labName,(byte)2);
    }
    ScienceTeacher(byte labHours){
        this("Sundaresan sir","Science","Science lab",labHours);
    }
    ScienceTeacher(String name,String subject,String labName,byte labHours){
        super(name,subject);
        this.labName=labName;
        this.labHours=labHours;
    }
    void conductLab(){
        System.out.println(name+" is coducting "+labName+" .");
    }
}

class PhysicsTeacher extends ScienceTeacher{
    String researchTopic;
    int experimentCount;
    PhysicsTeacher(){
        this("Karthick sir");
    }
    PhysicsTeacher(String name){
        this(name,"Physics");
    }
    PhysicsTeacher(String name,String subject ){
        this(name,subject,"Physics practical Lab");
    }
    PhysicsTeacher(String name,String subject,String labName){
        this(name,subject,labName,(byte)10);
    }
    PhysicsTeacher(String name,String subject,String labName,byte labHours){
        this(name,subject,labName,labHours,"Bernoulli Theorem");
    }
    PhysicsTeacher(String name,String subject,String labName,byte labHours,String experiment){
        this(name,subject,labName,labHours,experiment,10);
    }
    PhysicsTeacher(String name,String subject,String labName,byte labHours,String researchTopic,int experimentCount){
        super(name,subject,labName,labHours);
        this.researchTopic=researchTopic;
        this.experimentCount=experimentCount;
    }
    void guideProject(){
        System.out.println(name+" is guiding the students in "+researchTopic);
    }
}