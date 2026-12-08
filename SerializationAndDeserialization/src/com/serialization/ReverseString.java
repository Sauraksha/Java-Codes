package com.serialization;

public class ReverseString {
	public static void main(String[] args) {
		
		String s="Rudra Kalokhe";
		String rev="";
		String[] words=s.split(" ");
				
		for(int i=words.length-1;i>=0;i--)
		{
			rev=rev+words[i];
		}
		System.out.println(rev);
	}

}
