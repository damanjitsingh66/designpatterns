package com.example.demo;

public class HourGlassPattern {
	  public static void main(String[] args) {
		  
		  int i,j, row=7;
		  
		  for(i=0; i<row ; i++) {
			  
			  for(j=i-1; j>0; j--) {
				  
				  System.out.print(" ");
				  
			  }
			  System.out.println("*");
		  }
		 
	  }

	  }
