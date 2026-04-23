package firstSpringProject;

public class Repository {
    private String entiry;

	public Repository() {
		super();
		
	}

	public String getEntiry() {
		return entiry;
	}

	public void setEntiry(String entiry) {
		this.entiry = entiry;
	}

	@Override
	public String toString() {
		return "Repository [entiry=" + entiry + "]";
	}
    
}
