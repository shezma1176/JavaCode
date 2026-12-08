abstract class Content{
    String title;
    int baseDuration;
    
    Content(String title, int baseDuration){
        this.title = title;
        this.baseDuration = baseDuration;
    }
    
    abstract int calculateAccessTime();
}

class VideoContent extends Content{
    VideoContent(String title, int baseDuration){
        super(title, baseDuration);
    }
    
    @Override
    
    int calculateAccessTime(){
        int accessTime = baseDuration;
        
        if(baseDuration > 60){
            accessTime += 10;
        }
        
        return accessTime;
    }
}

class ArticleContent extends Content{
    ArticleContent(String title, int baseDuration){
        super(title, baseDuration);
    }
    
    @Override
    
    int calculateAccessTime(){
        return baseDuration / 2;
    }
}

public class Contents{
    public static void main(String[] args){
        
        Content c1 = new VideoContent("Java Tutorial", 80);
        Content c2 = new ArticleContent("OOP Concept", 30);
        
        System.out.println("Title: " + c1.title);
        System.out.println("Access Time: " + c1.calculateAccessTime() + " minutes");
        
        System.out.println();
        
        System.out.println("Title: " + c2.title);
        System.out.println("Access Time: " + c2.calculateAccessTime() + " minutes");
    }
}
