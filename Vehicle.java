package t1;

public abstract class Vehicle {
	private int persons;

	Vehicle(int persons) {
		this.persons = persons;
	}

	int getPersons() {
		return persons;
	}

	void setPersons(int persons) {
		if(persons > 0) {
		this.persons = persons;
	}
		else {
			System.out.println("Invalid person count");
		}
	}
	abstract int calculateToll();
    }

	
	


