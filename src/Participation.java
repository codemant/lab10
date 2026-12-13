public class Participation {

	private ResearchAssociate researchAssociates;
	private Project projects;
	private int hours;

	public Participation(ResearchAssociate researchAssociates, Project projects, int hours) {
		this.researchAssociates = researchAssociates;
		this.projects = projects;
		this.hours = hours;
	}

	public ResearchAssociate getResearchAssociate() {
		return researchAssociates;
	}

	public Project getProject() {
		return projects;
	}

	public int getHours() {
		return this.hours;
	}

	public void setHours(int hours) {
		this.hours = hours;
	}

}