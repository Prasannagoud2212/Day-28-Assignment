package com.codegnan.StringExamples;

import java.util.Scanner;

public class StringSuffix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String mainStr = sc.nextLine();
		String suffix = sc.nextLine();
		if(mainStr.endsWith(suffix)) {
			System.out.println("Yes");
		}else {
			System.out.println("No");
		}
		sc.close();

	}

}
