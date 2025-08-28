package com.telusko.DemoHql;

import java.util.Random;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.hibernate.service.ServiceRegistry;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Configuration config =new Configuration().configure().addAnnotatedClass(Student.class);
        ServiceRegistry registry=new StandardServiceRegistryBuilder().applySettings(config.getProperties()).build();
        SessionFactory sf=config.buildSessionFactory(registry);
        Session session=sf.openSession();
        session.beginTransaction();
//        Random r=new Random();
//        for(int i=1;i<=50;i++) {
//        	Student s=new Student();
//        	s.setRollno(i);
//        	s.setName("Name"+ i);
//        	s.setMarks(r.nextInt(10000));
//        	session.persist(s);
//        }
        	Query<Student> q=session.createQuery("from Student",Student.class);
        	List<Student> students=q.list();
        	for(Student s:students) {
        		System.out.println(s);
        	}
        session.getTransaction().commit();
    }
}
