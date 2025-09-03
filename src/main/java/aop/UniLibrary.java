package aop;

import org.springframework.stereotype.Component;

@Component
public class UniLibrary extends AbstractLibrary {
    public void getBook(){
        System.out.println("We take a book from university library");
    }

    public String returnBook(){
        System.out.println("Returning a book to university library");
        return "OK";
    }

    public void getMagazine(){
        System.out.println("We take a magazine from university library");
    }
}
