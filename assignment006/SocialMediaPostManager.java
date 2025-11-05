import java.util.Scanner;
class SocialMediaPostManager{
    public static void main(String[] ar){
        int count=0;
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the no of posts");
        int noOfPosts=input.nextInt();
        Post[] postList=new Post[noOfPosts];
        byte option=0;
        while(option !=6){
        System.out.println("1.Add New Post \n 2.Like a Post \n 3.Share a Post \n 4. Display All Posts \n 5.Find Most Popular Post \n 6.Exit ");
        System.out.println("Enter the option");
        option=input.nextByte();
        if(option==1){
            System.out.println("Enter the User Name");
            input.nextLine();
            String name=input.nextLine();
            System.out.println("Enter the Content");
            String content=input.nextLine();
            postList[count++]=new Post(name,content);
            System.out.println("Post Created Successfully");
        }
        else if(option==2){
            Post.displayAllPost(postList,count);
            System.out.println("Enter the no of post you want to like");
            byte postNo=input.nextByte();
            postList[postNo-1].likePost();
            System.out.println("You liked the post by "+postList[postNo-1].userName);
        }
        else if(option==3){
            Post.displayAllPost(postList,count);
            System.out.println("Enter the no of post you want to Share");
            byte postNo=input.nextByte();
            postList[postNo-1].sharePost();
            System.out.println("You shared the post by "+postList[postNo-1].userName);
        }
        else if(option==4){
             Post.displayAllPost(postList,count);
        }
        else if(option==5){
            int index=Post.findMostPopular(postList,count);
            System.out.println("The most popular Post");
            System.out.println("The post by "+postList[index].userName+" has most count of combined likes and shares with a total of "+(postList[index].likes+postList[index].shares));
        }
        else if(option==6){
            break;
        }
        else{
            System.out.println("Invalid input");
        }
        }
        System.out.println("Thank you ");
    }
}

class Post{
String userName ;
String content ;
int likes ;
int shares ;

Post(String inputName, String inputContent){
userName=inputName;
content=inputContent;
}

void likePost(){
    likes++;
}

void sharePost(){
    shares++;
}

void displayPost(){
    System.out.println("UserName : "+userName+" \n "+"Content Shared : "+content+"\nLikes : "+likes+"\nshares "+shares); 
}
static int findMostPopular(Post[] posts,int count){
    int total=0;
    int index=-1;
for(int i=0;i<count;i++){
    if(posts[i].likes+posts[i].shares>total){
    total=posts[i].likes+posts[i].shares;
    index=i;
    }
}
return index;
}
static void displayAllPost(Post[] posts,int count){
    for(int i=0;i<count;i++){
        posts[i].displayPost();
    }
}
}