package t1;

public class FourWheeler extends Vehicle{
	public FourWheeler(int persons) {
		super(persons);
	}

	@Override
	public int calculateToll() {
		int extra=0;
		if (getPersons()>4) {
			extra = (getPersons()-4) * 40;
	}
	  return 40 + extra;
}
}
	
	
	


