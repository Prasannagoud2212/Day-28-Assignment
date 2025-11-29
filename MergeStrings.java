package com.codegnan.StringExamples;

import java.util.Scanner;

public class MergeStrings {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        String s1 = sc.nextLine();
	        String s2 = sc.nextLine();

	        StringBuilder result = new StringBuilder();

	        int len1 = s1.length();
	        int len2 = s2.length();
	        int maxLen = Math.max(len1, len2);

	        for (int i = 0; i < maxLen; i++) {
	            if (i < len1) {
	                result.append(s1.charAt(i));
	            }
	            if (i < len2) {
	                result.append(s2.charAt(i));
	            }
	        }

	        System.out.println(result.toString());
	        sc.close();
	    }
	}



