import java.util.*;

public class Course {

	private Collection<Lecturer> lecturers = new ArrayList<>();
	private int id;
	private String name;
	private float hours;

	public Course(int id, String name, float hours) {
		this.id = id;
		this.name = name;
		this.hours = hours;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return this.name;
	}

	public float getHours() {
		return this.hours;
	}

	public void addLecturer(Lecturer l) {
		if (!lecturers.contains(l)) {
			lecturers.add(l);
		}
	}

	public Collection<Lecturer> getLecturers() {
		return lecturers;
	}

}