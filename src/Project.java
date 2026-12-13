import java.util.*;

public class Project {

	Collection<Participation> participation = new ArrayList<>();
	private String name;
	private Date start;
	private Date end;

	public Project(String name, Date start, Date end) {
		this.name = name;
		this.start = start;
		this.end = end;
	}

	public String getName() {
		return this.name;
	}

	public Date getStart() {
		return start;
	}

	public Date getEnd() {
		return end;
	}

	public Collection<Participation> getParticipation() {
		return participation;
	}

	public void addParticipant(ResearchAssociate r, int hours) {
		Participation p = new Participation(r, this, hours);
		participation.add(p);
		r.participation.add(p);
	}

}