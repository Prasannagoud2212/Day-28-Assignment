package com.codegnan.StringExamples;

import java.util.Scanner;

public class InsertString {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        String original = sc.nextLine();
	        int pos = Integer.parseInt(sc.nextLine().trim());
	        String toInsert = sc.nextLine();

	        String result = original.substring(0, pos) + toInsert + original.substring(pos);

	        System.out.println(result);
	        sc.close();
	    }
	}



