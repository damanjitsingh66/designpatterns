package com.example.demo;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.InvocationTargetException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import singleton.Samosa;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) throws NoSuchMethodException, SecurityException, InstantiationException,  IllegalArgumentException, InvocationTargetException, IllegalAccessException, FileNotFoundException, IOException, ClassNotFoundException, CloneNotSupportedException {
		SpringApplication.run(DemoApplication.class, args);
//	     Samosa samosa =  Samosa.getSamosa();
//	     System.out.println(samosa.hashCode());
//	     
//	     Samosa samosa1 = Samosa.getSamosa();
//	     System.out.println(samosa1.hashCode());
//	     
//	     
//	     System.out.println("below is eager way");
//	     
//	     System.out.println(Jalebi.getJalebi().hashCode());
//
//	     System.out.println(Jalebi.getJalebi().hashCode());
		
	/* 
	 * methods to break singleton design pattern
	 *
	 *1.Using reflection api
	 *Solution:-
	 *How to prevent it:-
	 * One - if object is already there => throw exception from inside constructor
	 * Two- use enum
	 * 
	 * 2.Deserialization
	 * Solution:-
	 * implementing readResolve Method
	 * 
	 * 3.Cloning
	 * solution- overriding 
	 */
		
		
		 Samosa samosa = Samosa.getSamosa();
		 System.out.println(samosa.hashCode());
		 
//		 
//		 Constructor<Samosa> constructor = Samosa.class.getDeclaredConstructor();
//		 constructor.setAccessible(true);
//		 Samosa s2 = constructor.newInstance();
//		 System.out.println(s2.hashCode());
		 
//		 
//		 ObjectOutputStream  oos = new ObjectOutputStream(new FileOutputStream("abc.ob"));
//		 oos.writeObject(samosa);
//		 System.out.println("serialization done.....");
//	
//		 ObjectInputStream ois = new ObjectInputStream(new FileInputStream("abc.ob"));
//		Samosa s2 =(Samosa) ois.readObject();
//		System.out.println(s2.hashCode());
//		
		 Samosa s2 = (Samosa) samosa.clone();
		 System.out.println(s2.hashCode());
	}

}
