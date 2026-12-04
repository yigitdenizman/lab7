import java.util.LinkedList;


public class BrowserHistory {
private LinkedList<WebPage> history;

    public BrowserHistory() {
         history = new LinkedList<>();
    }
    public void  visitPage(WebPage page){
        history.push(page);// yeni bir sayfa eklendiginde stackin en ustune eklenir


    }
    public void goBack(){
        if(history.size()>=2){
            history.pop();// en usttekini cikarir ve dondurur

        }else{
            System.out.println("No previous page available.");

        }
        

    }
public WebPage getCurrentPage(){
return history.peek();// peeek liste bossa zaten null dondurur

}
public void printHistory(){// gecmisi en yeniden en eskiye dogru yazdirir, listeyi degistirmeden.
    // burada pop() kullanirsak her yazilan sayfa silinir ve gecmis kaybolur o yuzden kullanmiyoruz. sadece uzerinde dolasiyoruz. linkedlist bastan sona dogru dolasilir
    if(history.isEmpty()){
        System.out.println("History is empty."); 
        return;// yazdirilacak bir sey yok metottan cik
    }
    for(WebPage page: history){
        System.out.println(page);
    }

}
public int getHistorySize(){
    return history.size();// stackteki sayfa sayisini dondurur
}

public void clearHistory(){
    history.clear();// tum gecmisi siler
}

}
