import java.util.*;

public class ResearchAssociate extends Employee {

	Collection<Participation> participation = new ArrayList<>();
	private Collection<Institute> institutes = new ArrayList<>();
	private String fieldOfStudy;

	public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
		super(ssNo, name, email);
		this.fieldOfStudy = fieldOfStudy;
	}

	public String getFieldOfStudy() {
		return this.fieldOfStudy;
	}

	/**
	 * @param fieldOfStudy
	 */
	public void setFieldOfStudy(String fieldOfStudy) {
		this.fieldOfStudy = fieldOfStudy;
	}

	/**
	 * @param i
	 */
	public void joinInstitute(Institute i) {
		if (!institutes.contains(i)) {
			institutes.add(i);
			i.addResearchAssociate(this);
		}
	}

	/**
	 * @param p
	 * @param hours
	 */
	public void joinProject(Project p, int hours) {
		p.addParticipant(this, hours);
	}

}