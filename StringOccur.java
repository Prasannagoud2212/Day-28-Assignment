package com.codegnan.StringExamples;

import java.util.Scanner;

public class StringOccur {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		char ch = sc.nextLine().charAt(0);
		int start = Integer.parseInt(sc.nextLine());
		int end = Integer.parseInt(sc.nextLine());
		int count = 0;
		for (int i = start; i<end; i++) {
			if(str.charAt(i)==ch) {
				count++;
			}
		}
		System.out.println(count);
		sc.close();
		
		

	}

}
