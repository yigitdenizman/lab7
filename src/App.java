public class App {
    public static void main(String[] args) {
     BrowserHistory browser =new BrowserHistory();
     //4 sayfayi verilen sirayla ziyaret et. Her biri oncekinin ustune push edilir bu yuzden stack
     //github-- stack overflow-- wikipedia-- google
     browser.visitPage(new WebPage("Google", "google.com"));
     browser.visitPage(new WebPage("Wikipedia", "wikipedia.org"));
     browser.visitPage(new WebPage("Stack Overflow", "stackoverflow.com"));
     browser.visitPage(new WebPage("GitHub", "github.com"));

     browser.printHistory();// gecmisi yazdir ve suanki sayfayi yazdir.
     System.out.println("Current: "+ browser.getCurrentPage());//en son eklenen gitbuk en ustte ve current sayfa 


     browser.goBack(); // github silinir current= stack overflow
     browser.goBack();// stack over flow silinir current = wikipedia
     // kalan wikipedia- google, size=2
     System.out.println("Current: "+ browser.getCurrentPage());
     System.out.println("Size: "+browser.getHistorySize());
// youtube'u ziyaret et ve guncel gecmisi yazdir
// youtube , wikipedia'nin ustune push edilir yani-- youtube, wikipedia, google

     browser.visitPage(new WebPage("YouTube", "youtube.com"));
    browser.printHistory();
// gecmisi temizle, yazdir, geri gitmeyi dene, currenti yazdir.
    browser.clearHistory();
    browser.printHistory();
    browser.goBack();
    System.out.println("Current: "+ browser.getCurrentPage());
    browser.visitPage(new WebPage("Google", "google.com"));
    browser.goBack();
    System.out.println("Current: "+ browser.getCurrentPage());

     
    }
}
