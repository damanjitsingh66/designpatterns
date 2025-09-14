package abstractFactory;

public class AndriodDeveloper implements Employee{

	@Override
	public int salary() {
		// TODO Auto-generated method stub
		return 50000;
	}

	@Override
	public String name() {
		System.out.println("i am android developer");
		return "ANDRIOD DEVELOPER";
	}

}
