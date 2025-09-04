package com.infobeans.project5;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        StandardServiceRegistry registry=new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        
        SessionFactory sessionfactory= new MetadataSources(registry).buildMetadata().buildSessionFactory();
       
        
        Session session=sessionfactory.openSession();
        System.out.println("hibernate is ready");
          
   Transaction tx=session.beginTransaction();
   
   Student s1=new Student();
  s1.setName("shivgami1");
  s1.setEmail("shivgamoi8@gmail.com");
     session.persist(s1);
   tx.commit();
   session.close();
   sessionfactory.close();
   
    }
}
