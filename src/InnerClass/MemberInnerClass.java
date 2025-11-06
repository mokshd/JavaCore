package InnerClass;

import java.util.ArrayList;
import java.util.List;

class Library{

    class Book{

        String title;
        String Author;

        public Book(String title, String author) {
            this.title = title;
            Author = author;
        }

        @Override
        public String toString() {
            return "Book{" +
                    "title='" + title + '\'' +
                    ", Author='" + Author + '\'' +
                    '}';
        }

    }
    List<Book> books;

    Library(){
        this.books=new ArrayList<>();
        Book book1=new Book("Success Story","Moksh");
        Book book2=new Book("Success Story Ready waiting for its release","Moksh");

        books.add(book1);
        books.add(book2);
    }

    void showBooks(){

        System.out.println(books);

     }
}

public class MemberInnerClass {
    public static void main(String[] args) {

        Library library=new Library();

       Library.Book book=library.new Book("Going to Win","Moksh");
        library.showBooks();
        library.books.add(book);
        library.showBooks();
    }
}
