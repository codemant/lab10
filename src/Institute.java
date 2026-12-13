import java.util.*;

public class Institute {

	private Collection<ResearchAssociate> researchAssociates = new ArrayList<>();
	private String name;
	private String address;

	public Institute(String name, String address) {
		this.name = name;
		this.address = address;
	}

	public String getName() {
		return this.name;
	}

	public String getAddress() {
		return this.address;
	}

	// только добавляет в список (обратной связи здесь нет, чтобы не было рекурсии)
	public void addResearchAssociate(ResearchAssociate r) {
		if (!researchAssociates.contains(r)) {
			researchAssociates.add(r);
		}
	}

	public Collection<ResearchAssociate> getResearchAssociates() {
		return researchAssociates;
	}

}