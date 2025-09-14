package singleton;

public class Jalebi {

	private static Jalebi jalebi = new Jalebi();
	
	//static variable will initialize first
	//during the class load new jalebi object comes
	//in terms of usage its not best it can increase the complexing suppose client do not use this obj but it will still load
	public static Jalebi getJalebi() {
		return jalebi;
	}
	
}
