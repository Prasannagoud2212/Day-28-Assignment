package com.codegnan.StringExamples;

import java.util.Scanner;

public class StrConcatenate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s1 = sc.nextLine();
		String s2 = sc.nextLine();
		String result = s1.concat(s2);
		System.out.println(result);
		sc.close();

	}

}
