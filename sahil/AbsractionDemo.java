package com.sahil;

abstract class ATM {
	abstract void Withdraw();

}class extends ATM{

	void withdraw() {
		System.out.println("Money withdraw successfully")
	}
}

public class AbsractionDemo {
	public static void main(string[]args) {
		ATM a = new HDFC();
		a.withdraw();
	}
}