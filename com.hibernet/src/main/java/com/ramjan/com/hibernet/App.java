package com.ramjan.com.hibernet;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class App 
{
    public static void main( String[] args )
    {
         Configuration cf = new Configuration();
         cf.configure();
         
         SessionFactory session = cf.buildSessionFactory();
         Session s = session.openSession();
         Transaction t = s.beginTransaction();
         // Insert Opeartion 
//         User u = new User();
//           u.setName("Ramjan Gori");
//           u.setCourse("Java Full Stack");
//           u.setAddress("jaipur");
//           
//           try {
//        	   
//        	   s.save(u);	
//        	   t.commit(); 	   
//           }
//           catch(Exception e){
//        	   
//        	   t.rollback();
//        	   e.printStackTrace();	   
//           }
           
           // Select Operation 
//           try {
//        	   User s1 =  s.get(User.class, 1);
//        	   if(s1==null) {
//        		   System.out.println("User Not Found");
//        	   }
//        	   else {
//        		   System.out.println( "User Details " + s1);
//        	   }
//        	  
//        	   
//           }
//           catch(Exception e) {
//        	   System.out.println("Some Error Occure ..");
//           }
           
           // update Operation 
        
//         try {
//        	    
//
//        	    User s2 = s.get(User.class, 1);
//
//        	    if (s2 != null) {
//        	        s2.setCourse("Spring Boot");
//        	        s.saveOrUpdate(s2);
//        	        System.out.println("Updated Successfully");
//        	    } else {
//        	        System.out.println("User Not Found");
//        	    }
//
//        	    t.commit();
//
//        	} catch (Exception e) {
//        	    e.printStackTrace();
//        	}
         
         // delete 
     

         User u = s.get(User.class, 1);  

         if (u != null) {
             s.remove(u);   
             System.out.println("User Deleted");
         } else {
             System.out.println("User Not Found");
         }

         t.commit();
         
        		
           
    }
}
