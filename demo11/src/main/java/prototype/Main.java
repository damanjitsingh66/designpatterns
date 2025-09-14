package prototype;

public class Main {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("creating prototype design pattern");	
		NetworkConnection networkConnection = new NetworkConnection();
		
		networkConnection.setIp("223.190.73.5");
		networkConnection.loadVeryImportantData();
		
		System.out.println(networkConnection);
		
		//we want new object of network connection
		try{
			NetworkConnection newNetworkConnection2 = (NetworkConnection)networkConnection.clone();
			NetworkConnection newNetworkConnection3 = (NetworkConnection)networkConnection.clone();
			
			networkConnection.getDomains().remove(0); 
			System.out.println(networkConnection);
			System.out.println(newNetworkConnection2);
			System.out.println(newNetworkConnection3);
		}
		catch(CloneNotSupportedException ex) {
			ex.printStackTrace();
		}
	}
}
