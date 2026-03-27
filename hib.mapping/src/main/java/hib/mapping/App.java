package hib.mapping;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
        Configuration cfg = new Configuration().configure();
        SessionFactory fact = cfg.buildSessionFactory();
        
        Session sess = fact.openSession();
        Transaction tx = sess.beginTransaction();
        
        //one to one mapping
//        Person p = new Person();
//        Aadhaar a = new Aadhaar(111, "Amit", "Banglore", "M", "02/09/2004", p);
//        p.setId(1);
//        p.setAadhaar(a);
//        
//        sess.persist(a);
//        sess.persist(p);
        
        //many to one
//        Company c= new Company();
//        Employee emp1 = new Employee(11, "Chandan", "Developer", 50000, c);
//        Employee emp2 = new Employee(12, "Suman", "Developer", 45000, c);
//        Employee emp3 = new Employee(13, "Rahul", "Data", 30000, c);
//        
//        List<Employee> empList = new ArrayList<Employee>();
//        empList.add(emp1);
//        empList.add(emp2);
//        empList.add(emp3);
//        
//        c.setcId(001);
//        c.setEmpList(empList);
//        
//        sess.persist(c);
//        sess.persist(emp1);
//        sess.persist(emp2);
//        sess.persist(emp3);
        
        
        //many to many
        
        Interview i1 = new Interview();        
        Interview i2 = new Interview();        
        Interview i3 = new Interview();
        Interview i4 = new Interview();
        
        //list for c1
        List<Interview> iList1 = new ArrayList<Interview>();
        iList1.add(i1);
        iList1.add(i2);
        
        //list for c2
        List<Interview> iList2 = new ArrayList<Interview>();
        iList2.add(i1);
        iList2.add(i3);
        
        //list for c3
        List<Interview> iList3 = new ArrayList<Interview>();
        iList3.add(i2);
        iList3.add(i3);
        iList3.add(i4);
        
        Candidate c1 = new Candidate(111, "Sumit", iList1);
        Candidate c2 = new Candidate(222, "Anya", iList2);
        Candidate c3 = new Candidate(333, "Ravi", iList3);
        
        List<Candidate> cList1 = new ArrayList<Candidate>();
        cList1.add(c1);
        cList1.add(c1);
        
        List<Candidate> cList2 = new ArrayList<Candidate>();
        cList2.add(c1);
        cList2.add(c3);
        
        List<Candidate> cList3 = new ArrayList<Candidate>();
        cList3.add(c2);
        cList3.add(c3);
        
        List<Candidate> cList4 = new ArrayList<Candidate>();
        cList4.add(c3);
        
        i1.setiId(1);
        i1.setiName("TCS");
        i1.setCandList(cList1);
        
        i2.setiId(2);
        i2.setiName("HCL");
        i2.setCandList(cList2);
        
        i3.setiId(3);
        i3.setiName("IBM");
        i3.setCandList(cList3);
        
        i4.setiId(4);
        i4.setiName("CGI");
        i4.setCandList(cList4);
        
        sess.persist(i1);
        sess.persist(i2);
        sess.persist(i3);
        sess.persist(i4);
        
        sess.persist(c1);
        sess.persist(c2);
        sess.persist(c3);
        
        
        tx.commit();
    }
}
