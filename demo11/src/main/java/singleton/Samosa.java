package singleton;

import java.io.Serializable;

public class Samosa implements Serializable {

//	using enum for prevention of breaking of singleton design pattern
	//public enum Samosa {
//
//		INSTANCE
//	
	
	
	private static Samosa samosa;
	
	private Samosa() {
		if(samosa!=null) {
			throw new RuntimeException("you are trying to break singleton design pattern");
		}
		
	}
	//lazy way of creating single obj
	public static Samosa getSamosa() {
		
		//now i used synchronized with this method only one thread can access the method (method synchronization)
		
		
		//method synchronization is not a good approach if we have to synchronize only one line then we can use
	    //block synchronization 
         if(samosa==null) {
        	 
        	 synchronized(Samosa.class) {
        		 if(samosa==null) {
        	 samosa  = new Samosa();
        		 }
        	 }
         }
		//this way is not thread specific if two threads will access this same method then two objects will be created
         return samosa;
	}
	public Object readResolve() {
		return samosa;
				}
	@Override
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
				}
}
