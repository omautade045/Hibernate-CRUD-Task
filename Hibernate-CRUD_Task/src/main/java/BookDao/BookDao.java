package BookDao;

import java.util.List;

import com.tka.pojo.Book;

public interface BookDao {
public void insertbook(Book book);
public List<Book> getAllBooks();
public Book getBookById(int id);
public void updateBook(Book book);
public void deleteBook(int id);
}
