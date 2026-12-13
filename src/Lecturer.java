import java.util.*;

public class Lecturer extends ResearchAssociate {

	private Collection<Course> courses = new ArrayList<>();

	public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
		super(ssNo, name, email, fieldOfStudy);
	}

	/**
	 * @param c
	 */
	public void teach(Course c) {
		if (!courses.contains(c)) {
			courses.add(c);
			c.addLecturer(this);
		}
	}

	public Collection<Course> getCourses() {
		return courses;
	}

}