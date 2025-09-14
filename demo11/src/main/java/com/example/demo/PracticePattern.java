package com.example.demo;

public class PracticePattern {
	
	public static void main(String[] args) {
		
		int row=7;
		
		for(int i=1; i<=row; i++) {
			
			for(int j=1; j<=row;j++) {
				 if((i==1 && (j==1||j==7)) || (i==7 && (j==1||j==7))){
					System.out.print("2 ");
				}
				 else if((i==1 || i==7) ||(j==7) ||(j==1)) {
				System.out.print("1 ");
				}
				else if(((j==2||j==6) &&  i==2)||((j==3||j==5) && i==3) ||((j==3||j==5) && i==5)||((j==2||j==6) && i==6)) {
					System.out.print("2 ");
				}
				else if((i==4 && j==4)){
					System.out.print("3 ");
				}
				else {
					System.out.print("  ");
				}
			}
			
			System.out.println();
			
		}
		
	}

}
