package adaptor;

public class Adapter implements AppleCharger{
	
	private AndriodCharger charger;

	@Override
	public void chargePhone() {
		charger.ChargeAndriodPhone();
		System.out.println("your phone is charging");
	}
	public Adapter(AndriodCharger charger) {
		super();
		this.charger = charger;
	}

}
