package hib.mapping;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Configuration cfg = new Configuration().configure();
        SessionFactory fact = cfg.buildSessionFactory();
        
        Session sess = fact.openSession();
        Transaction tx = sess.beginTransaction();
        
        
        Person p = new Person();
        Aadhaar a = new Aadhaar(111, "Amit", "Banglore", "M", "02/09/2004", p);
        p.setId(1);
        p.setAadhaar(a);
        
        sess.persist(a);
        sess.persist(p);
        
        tx.commit();
    }
}
