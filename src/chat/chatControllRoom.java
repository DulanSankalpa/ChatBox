
package chat;

import java.util.ArrayList;


public class chatControllRoom {
    private ArrayList <chatWindow>ChatWindowlist=new ArrayList<>();
    
    public void addchatWindow(chatWindow ChatWindow){
        ChatWindowlist.add(ChatWindow);
    }
    public void removeChatWindow(chatWindow ChaWindow){
        ChatWindowlist.remove(ChaWindow);
    }
    public void sendMassage(String Massage){
        for (chatWindow window : ChatWindowlist) {
            window.setMessage(Massage);
        }
    }
}
