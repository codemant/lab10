import java.util.*;

public class Faculty {

	public Employee dean;
	private Collection<Institute> institutes = new ArrayList<>();
	private String name;

	public Faculty(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void addInstitute(Institute i) {
		if (!institutes.contains(i)) {
			institutes.add(i);
		}
	}

	public Collection<Institute> getInstitutes() {
		return institutes;
	}

	public void setDean(Employee e) {
		this.dean = e;
	}

	public Employee getDean() {
		return this.dean;
	}

}