package com.codegnan.StringExamples;

import java.util.Scanner;

public class SubStringExist {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        String mainStr = sc.nextLine();
	        String subStr = sc.nextLine();

	        if (mainStr.contains(subStr)) {
	            System.out.println("Yes");
	        } else {
	            System.out.println("No");
	            sc.close();
	        }
	    }
	}



