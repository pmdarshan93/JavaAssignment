import java.util.Scanner;

class playerPerformanceTracking{
public static void main(String args[]){
    Scanner input=new Scanner(System.in);

      System.out.println("Enter the cricket team name");
    CricketPlayer.teamName=input.nextLine();

    System.out.println("Enter no of players");
    byte players=input.nextByte();

    CricketPlayer[] playerList=new CricketPlayer[players];
    input.nextLine();

    for(int i=0;i<players;i++){
        System.out.println("Enter the name of the cricket player");
        String name=input.nextLine();
        System.out.println("Enter the runs he scored");
        int runs=input.nextInt();
        System.out.println("Enter the wickets he taken");
        int wickets=input.nextInt();
        playerList[i]=new CricketPlayer(name,runs,wickets);
        input.nextLine();
    }

    CricketPlayer.displayPlayers(playerList);
        System.out.println("--Star Players--");
     System.out.println(CricketPlayer.findStarPlayers(playerList));
    int highestrunScorerIndex= CricketPlayer.highestRunScorer(playerList);
    System.out.println("--Highest runscorer--");
    System.out.println("The highest Run Getter is "+playerList[highestrunScorerIndex].playerName);
    System.out.println("He scored "+playerList[highestrunScorerIndex].runsScored+" with average of "+ CricketPlayer.average(playerList));
}

 
}


class CricketPlayer{
String playerName;
int runsScored;
int wicketsTaken ;
static String teamName;
CricketPlayer(String name,int run,int wkt){
    playerName=name;
    runsScored=run;
    wicketsTaken=wkt;
}
void displayPlayerInfo(){
    System.out.print("Name : "+playerName+" | "+"Runs Scored : "+runsScored+" | "+"Wickets taken : "+wicketsTaken+" | "+"Team Name : "+teamName);
}
boolean isStarPerformer(){
    if(runsScored>50 || wicketsTaken>3){
        return true;
    }
    else 
    return false;
} 
static void displayPlayers(CricketPlayer[] playerList){
          for(int i=0;i<playerList.length;i++){
        playerList[i].displayPlayerInfo();
        System.out.println();
        }
    }

    static String findStarPlayers(CricketPlayer[] playerList){
        String output="";
         for(int i=0;i<playerList.length;i++){
        if(playerList[i].isStarPerformer())
        output+=playerList[i].playerName+"\n";
    }
    return output;
    }

    static int highestRunScorer(CricketPlayer[] playerList){
    int highestRunIndex=0;
    for(int i=0;i<playerList.length;i++){
        if(playerList[i].runsScored>playerList[highestRunIndex].runsScored){
            highestRunIndex=i;
        }
    }
    return highestRunIndex;
    }

    static int average(CricketPlayer[] playerList){
        int total=0;
        for(int i=0;i<playerList.length;i++){
            total+=playerList[i].runsScored;
        }
        return total/playerList.length;
    }
}