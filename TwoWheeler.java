package t1;

public class TwoWheeler extends Vehicle{
		public TwoWheeler(int persons) {
			super(persons);
		}

		@Override
		public int calculateToll() {
			int extra=0;
			if (getPersons()>2) {
				extra = (getPersons()-2) * 10;
		}
		  return 20 + extra;
	}
	}
		
		
		


