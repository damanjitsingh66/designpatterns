package observer;

public class Demo {

	public static void main(String[] args) {
		
		YoutubeChannel channel = new YoutubeChannel();
		
		Subscriber aman = new Subscriber("aman");
		
		channel.subscribe(aman);
		
Subscriber raman = new Subscriber("raman");
		
		channel.subscribe(raman);
		
		channel.notifyChanges("arms day vlog");
		channel.notifyChanges("leg day vlog");
		
	}

}
