import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.MyConfig;

public class Main {
  public static void main(String[] args) {
	AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(MyConfig.class);
	    Object o = ac.getBean("eobj");
	    Object o1 = ac.getBean("mobj");
	    Object o2 = ac.getBean("dobj");
	    System.out.println(o);
	    System.out.println(o1);
	    System.out.println(o2);

	    
}
}
