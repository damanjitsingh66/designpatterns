package adaptor;

public class Demo {
	
	public static void main(String[] args) {
		
		System.out.println("program started ");
//		previously for charging iphone with apple charger
//		AppleCharger charger = new ChargerXYZ();

		AppleCharger charger = new Adapter(new DKCharger());
		
		Iphone13 iphone13 = new Iphone13(charger);
		
		iphone13.chargeIphone();
		
	}

}
