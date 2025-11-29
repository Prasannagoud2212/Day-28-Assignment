package com.codegnan.StringExamples;

import java.util.Scanner;

public class Stringlength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s1 = sc.nextLine();
		String s2 = sc.nextLine();
		if(s1.length()==s2.length()) {
			System.out.println("True");
		}else {
			System.out.println("fasle");
		}
		sc.close();

	}

}
