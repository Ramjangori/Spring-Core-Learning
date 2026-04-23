package firstSpringProject;

import java.util.List;
import java.util.Map;

public class Demo2 {
	private List<Integer> age;
	private Map<String,String> course;
	public Demo2() {
		super();
		
	}
	@Override
	public String toString() {
		return "Demo2 [age=" + age + ", course=" + course + "]";
	}
	public List<Integer> getAge() {
		return age;
	}
	public void setAge(List<Integer> age) {
		this.age = age;
	}
	public Map<String, String> getCourse() {
		return course;
	}
	public void setCourse(Map<String, String> course) {
		this.course = course;
	}
	

}
