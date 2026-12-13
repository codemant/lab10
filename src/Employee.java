public abstract class Employee {

	private Faculty faculty;
	private int ssNo;
	private String name;
	private String email;
	private static int counter;

	public int getSsNo() {
		return this.ssNo;
	}

	public String getName() {
		return this.name;
	}

	public String getEmail() {
		return this.email;
	}

	/**
	 * @param ssNo
	 * @param name
	 * @param email
	 */
	public Employee(int ssNo, String name, String email) {
		this.ssNo = ssNo;
		this.name = name;
		this.email = email;
		counter++;
	}

	public static int getCounter() {
		return counter;
	}

}