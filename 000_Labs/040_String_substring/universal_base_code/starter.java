/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter a word:");
		String word=sc.nextLine();
		int z=0;
		for(int i=0;i<word.length();i++){
			System.out.print(z+" ");
			System.out.println(word.substring(z,z+1));
			z++;
		}


		
	}
}
