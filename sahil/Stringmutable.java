package com.sahil;

public class Stringmutable {
	public static void main (String[]args) {
		StringBuilder sb = new StringBuilder ("java");
		
		sb.append("Progarmming");
		sb.insert(0,"learn");
		sb.replace(6,10,"core");
		sb.delete(0, 6);
		sb.reverse();
		System.out.println(sb);
		}

}
