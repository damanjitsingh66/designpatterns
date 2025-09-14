package com.example.demo;

public class Problem1 {
	
	public static void main(String[] args) {
		int rows=4;
		for(int i=1; i<=rows; i++) {
			 
			 for(int j=4; j>=i; j--) {
				 
				 System.out.print(" ");
			 }
			 for(int k=1; k<=i; k++) {
				 
				 
				 if(k==1 || i==2 && k==2 || i==3 && k==3 || i==4 && k==4) {
					 System.out.print(" 1");
				 }
				 if(i==3 && k==2) {
					 System.out.print(" 2");
				 }

				 if((i==4) && (k==2 || k==3)) {
					 System.out.print(" 3");
				 }
			 }
			 System.out.println();
		 }
		 for(int i=rows; i>=1; i--) {
			 
			 for(int j=5; j>=i; j--) {
				 
				 System.out.print(" ");
			 }
			 for(int k=2; k<=i; k++) {
				 
				 if(k==2 || i==4 && k==4 || i==3 && k==3) {
					 System.out.print(" 1");
				 }
				 if(i==4 && k==3) {
					 System.out.print(" 2");
				 }
			 }
			 System.out.println();
		 } 
	}

}
