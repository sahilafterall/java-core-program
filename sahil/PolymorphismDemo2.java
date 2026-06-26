package com.sahil;

class women {
	public void work() {
		System.out.println("women is working");

	}
}

class Teacher extends women {
	public void work(){
		System.out.println("Teacher is teaching")
	}
}

public class PolymorphismDemo2 {
	public static void main(string[] args) {
		women w = new women();
		w.work();
	}

}
