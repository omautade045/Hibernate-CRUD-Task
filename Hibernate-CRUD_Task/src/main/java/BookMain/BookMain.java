package BookMain;

import com.tka.pojo.Book;

import BookDao.BookDao;
import BookDaoImpl.Daoimpl;

public class BookMain {
public static void main(String[] args) {
	Book book=new Book();
book.setBookname("Python pro");
book.setAuthor("Lord py");
book.setPrice(1000);

   BookDao dao=new Daoimpl(); //loosse coupling
   
//   dao.insertbook(book); // insert operation
   
//   dao.getAllBooks(); //Read operation
   
//   Book result= dao.getBookById(2); // search operation
//   System.out.println(result);
//   
//   BookDao dao2=new Daoimpl();
//   
//   Book book2 = dao.getBookById(1); //Update operation
//   book2.setBookname("Advamce java");
//   book2.setAuthor("Hamin sward");
//   book2.setPrice(20000);
//   
//   dao2.updateBook(book2);
//   
//   dao.getAllBooks();
//   
//   dao.deleteBook(1);
   
   dao.getAllBooks();

   
   

   
   
   
   
}

}
