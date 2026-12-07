// 9. Write a Java program to create an interface Searchable with a method search(String keyword) that searches for a given keyword in a text document. Create two classes Document and WebPage that implement the Searchable interface and provide their own implementations of the search() method.

interface Searchable {
       boolean search(String keyword);
}

class Document implements Searchable {
       private String document;

       public Document(String document) {
              this.document = document;
       }

       public boolean search(String keyword) {
              return document.contains(keyword);
       }
}

class WebPage implements Searchable {
       private String webPage;

       public WebPage(String webPage) {
              this.webPage = webPage;
       }

       public boolean search(String keyword) {
              return webPage.contains(keyword);
       }
}

public class Nine {
       public static void main(String[] args) {
              Document document = new Document("This is a Interface Documnet.");
              WebPage webPage = new WebPage("This a Interface webpage.");
              System.out.println("Document contains keyword 'Interface': ");
              System.out.println(document.search("Interface"));
              System.out.println();

              System.out.println("Webpage contains keyword 'webpage': ");
              System.out.println(webPage.search("webpage"));
       }
}
