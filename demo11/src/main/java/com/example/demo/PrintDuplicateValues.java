package com.example.demo;

public class PrintDuplicateValues {

	  public static void main(String[] args) {
		  
       
       int[] arr = {4,16,10,3,8,12,10,21,11,13,19,2,7,5,8,4};
		 int n= arr.length;
		 int temp;
		 for(int i=0; i<n; i++) {
			 for(int j=i+1; j<n; j++) {
			  if(arr[i]>arr[j]) {
				  temp = arr[i];
				  arr[i]= arr[j];
				  arr[j]=temp;
				}
			}
		
		 }
		 
		 
		 int n1=duplicateElements(n,arr);		 
		 for(int i=0; i<n1; i++) {
			 System.out.print(arr[i]+", ");
		 }
		 
	 }
	 public static int duplicateElements(int n, int[] arr) {
		 int j=0;
		 int[] temp = new int[n];
		 for(int i=0; i<n-1;i++) {
			 if(arr[i]==arr[i+1]) {
				 temp[j++]=arr[i];
			 }
		 }
			 temp[j++] = arr[n-1];
			for(int i=0;i<j; i++) {
				arr[i]= temp[i]; 
			}
			 
		return j; 
	 }


       
		  
	
	
}
