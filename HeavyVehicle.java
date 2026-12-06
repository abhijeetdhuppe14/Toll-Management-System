package t1;

public class HeavyVehicle extends Vehicle{

		public HeavyVehicle(int persons) {
			super(persons);
		}

		@Override
		public int calculateToll() {
			int extra=0;
			if (getPersons()>6) {
				extra = (getPersons()-6) * 100;
		}
		  return 60 + extra;
	}
	}
		
		
		


