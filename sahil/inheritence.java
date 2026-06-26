package com.sahil;
 
interface ATM 1 {
	void withdraw() {
	void show();
	}
class axis implements ATM1{
	public void withdraw() {
		System.out.println("Money withdraw successfully");
		}
	
}

public class inheritence {
	public static void main(string[]args) {
		
		axis a = new axis();
		a.withdraw();
	}
}

}
