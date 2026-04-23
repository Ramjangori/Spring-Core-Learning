package in.driver;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("dobj")
public class Driver {
	@Value("Ramjan")
    private String name;
	@Value("Seivra")
	 private String CarName;
	@Override
	public String toString() {
		return "Driver [name=" + name + ", CarName=" + CarName + "]";
	}
	
}
