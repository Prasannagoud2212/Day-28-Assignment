package com.codegnan.StringExamples;

import java.util.Scanner;

public class ReplaceString {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        String str = sc.nextLine();
	        char oldChar = sc.nextLine().charAt(0);
	        char newChar = sc.nextLine().charAt(0);

	        String result = str.replace(oldChar, newChar);

	        System.out.println(result);
	        sc.close();
	    }
	}



