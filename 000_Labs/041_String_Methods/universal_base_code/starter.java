/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc=new Scanner(System.in);
		BaseClass test = new BaseClass();

		System.out.println("Enter your first and last name with a space in the middle.");
		String name=sc.nextLine();
		boolean lastcheck=false;
		for(int i=0;i<name.length();i++){
			if(name.substring(i,i+1).equals(" ")){
				System.out.println("Your last name is:"+name.substring(i));
				lastcheck=true;
			}
			
		}
		if(lastcheck==false){
				System.out.println("You didn't enter a space.");
			}
		


		
	}
}
