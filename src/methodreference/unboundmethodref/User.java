package methodreference.unboundmethodref;

public class User {

	String name;
	String firstName;
	String lastName;
	
//	now User class is modified It has both firstName and lastName
	public User() {
		
		
	}

	public User(String name) {
		
		this.name = name;
	}
	
	

	public User(String name, String firstName, String lastName) {
		super();
		this.name = name;
		this.firstName = firstName;
		this.lastName = lastName;
	}
	
	

	public User(String firstName, String lastName) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	@Override
	public String toString() {
		return firstName + " "+ lastName ;
	}

	
	
	
	
}
