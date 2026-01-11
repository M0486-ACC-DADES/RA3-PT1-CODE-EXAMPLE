package es.ilerna.M0486.ra3.pt1.code.example.domain;

public class Student {

	private int id;
	private String dni;
	private String firstName;
	private String lastName;
	private int age;
	
	public Student() {
		super();
	}
	
	public Student(int id, String dni, String firstName, String lastName, int age) {
		super();
		this.id = id;
		this.dni = dni;
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", dni=" + dni + ", firstName=" + firstName + ", lastName=" + lastName + ", age="
				+ age + "]";
	}
}
