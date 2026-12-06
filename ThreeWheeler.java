package t1;

public class ThreeWheeler extends Vehicle{
	public ThreeWheeler(int persons) {
		super(persons);
	}

	@Override
	public int calculateToll() {
		int extra=0;
		if (getPersons()>3) {
			extra = (getPersons()-3) * 20;
	}
	  return 30 + extra;
}
}
	
	
	
	


