package com.raksha;
public class CallByValue {
	private static void change(int x[]) {
		x[0] = 100;
	}
	
	public static void main(String[] args) {
		int arr[] = {10, 20, 30, 40, 50};
		int x = 5;
		System.out.println(arr[0]);
		
		change(arr);
		
		System.out.println(arr[0]);
	}

}
