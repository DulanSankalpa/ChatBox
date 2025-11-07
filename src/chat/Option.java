package chat;

public class Option {
    public static void main(String[] args) {
       chatControllRoom c1=new chatControllRoom();
       c1.addchatWindow(new chatWindow(c1,"Dulan"));
       c1.addchatWindow(new chatWindow(c1,"Shamal"));
       c1.addchatWindow(new chatWindow(c1,"Tharusha"));
    }
 
}
