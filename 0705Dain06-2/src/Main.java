
class BoardPost{
    String title;
    String content;
    private int viewCount;

    BoardPost(String title, String content){
        this.title = title;
        this.content = content;
    }

    void read(){
        viewCount++;
        if (this.viewCount >= 10) {
            System.out.println("[인기] "+ this.title);}
        else {
            System.out.println(this.title);}
        System.out.println(": " + this.content);
    }

}

public class Main{
    public static void main(String[] args) {
        BoardPost javaJul = new BoardPost("안녕하세요", "자바줄래입니다.");
        for(int i=0; i<12; i++){
            javaJul.read();
        }
    }
}

