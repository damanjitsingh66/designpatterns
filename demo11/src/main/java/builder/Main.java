package builder;

public class Main {

	public static void main(String[] args) {
		
		User user1 = new User.UserBuilder().setUserId("USERID123").setEmailId("damanjit353030@gmail.com").setUserName("Damanjit").build();
		System.out.println(user1);
		
		User user2 = new User.UserBuilder().setUserId("USERID1234").setEmailId("damanjit353031@gmail.com").setUserName("Damanjit1").build();
		System.out.println(user2);
	}
}
