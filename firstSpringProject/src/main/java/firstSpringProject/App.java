package firstSpringProject;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
  public static void main(String[] args) {
	ApplicationContext ac = new ClassPathXmlApplicationContext("config.xml");
	            Demo1 d = (Demo1) ac.getBean("Demo1");
	            Demo2 d2 = (Demo2) ac.getBean("Demo2");
//	            System.out.println(d);
//	            System.out.println(d2);
	            
	            Service c  =(Service) ac.getBean("ser");
	            System.out.println(c);
}
}
