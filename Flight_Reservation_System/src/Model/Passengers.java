package Model;

public class Passengers {

	private String name;
	private int age;
	private String passportNumber;
	
	public Passengers(String name, int age, String passportNumber) {
		
		this.name = name;
		this.age = age;
		this.passportNumber = passportNumber;
	}

	public String getName() {
		return name;
	}

	
	public int getAge() {
		return age;
	}

	
	public String getPassportNumber() {
		return passportNumber;
	}


	
}
