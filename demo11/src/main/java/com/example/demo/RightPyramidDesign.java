package com.example.demo;

public class RightPyramidDesign {

  public static void main(String[] args) {
	  
	  int n=4;
	  
	  for(int i=1;i<=n;i++) {
		  for(int j=1;j<=i;i++) {
              System.out.print(" ");			  
		  }
		   System.out.println("*");	
	  }
  }
}
