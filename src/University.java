import java.util.*;

public class University {

	private List<Faculty> faculties = new ArrayList<>();
	private String name;

	public University(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void addFaculty(Faculty f) {
		if (!faculties.contains(f)) {
			faculties.add(f);
		}
	}

	public List<Faculty> getFaculties() {
		return faculties;
	}

	public int getEmployeeCount() {
		return Employee.getCounter();
	}

}