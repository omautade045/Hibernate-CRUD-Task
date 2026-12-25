package BookDaoImpl;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.tka.pojo.Book;

import BookDao.BookDao;

public class Daoimpl implements BookDao {


	 public void insertbook(Book book) {
		 
    Configuration configuration =new Configuration();
    
    configuration.configure("hibernate.cfg.xml");
    
    SessionFactory sessionfactory=configuration.buildSessionFactory();
    
    Session session= sessionfactory.openSession();	
    
    Transaction transaction = session.beginTransaction();

    session.save(book);

    transaction.commit();

    session.close();
    sessionfactory.close();
    

    System.out.println("Book inserted successfully!");
    
	 }
	 
	 public List<Book> getAllBooks(){
		 Configuration configuration = new Configuration();
		    configuration.configure("hibernate.cfg.xml");

		    SessionFactory sessionFactory = configuration.buildSessionFactory();

		    Session session = sessionFactory.openSession();

		    List<Book> books = session.createQuery("from Book", Book.class).list();
		    
		    for (Book book : books) {
		        System.out.println(book);
		    }

		    session.close();
		    sessionFactory.close();

		    return books;
	 }
	 
	 public Book getBookById(int id) {
		 Configuration configuration = new Configuration();
		    configuration.configure("hibernate.cfg.xml");

		    SessionFactory sessionFactory = configuration.buildSessionFactory();

		    Session session = sessionFactory.openSession();
		    
		    Book book= session.get(Book.class, id);
		    session.close();
		    sessionFactory.close();
		    
		 return book;
	 }
	 
	 public void updateBook(Book book) {
		 Configuration configuration = new Configuration();
		    configuration.configure("hibernate.cfg.xml");

		    SessionFactory sessionFactory = configuration.buildSessionFactory();

		    Session session = sessionFactory.openSession();
		    
		    Transaction transaction = session.beginTransaction();

		    session.update(book);

		    transaction.commit();

		    session.close();
		    sessionFactory.close();

		    System.out.println("Book updated successfully!");
		 
	 }
	 
	 public void deleteBook(int id) {
		 Configuration configuration = new Configuration();
		    configuration.configure("hibernate.cfg.xml");

		    SessionFactory sessionFactory = configuration.buildSessionFactory();

		    Session session = sessionFactory.openSession();
		    
		    Transaction transaction = session.beginTransaction();
		    
		    // using load	
		    
//		    Book book = session.load(Book.class, id);
//		    
//		    try {
//		        Book book = session.load(Book.class, id);
//		        session.delete(book);
//		        System.out.println(book.getBookname());
//		    } catch (ObjectNotFoundException e) {
//		        System.out.println("Book not found");
//		    }

		    
		    Book book = session.get(Book.class, id);
		    
		    if(book!=null) {
			    session.delete(book);
			    System.out.println("Book deleted successfully...");

		    }else {
		    	System.out.println("Book not found");
		    }


		    transaction.commit();

		    session.close();
		    sessionFactory.close();

		 
	 }

}
