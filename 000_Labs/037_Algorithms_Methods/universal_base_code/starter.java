/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int[] arr=new int[100];
		for(int i=0;i<100;i++){
			int y=(int)(Math.random()*100+1);
			arr[i]=y;
		}
		BaseClass array=new BaseClass();
		array.toStringArray(arr);
		System.out.println("Min: "+array.getArrayMin(arr));
		System.out.println("Max: "+array.getArrayMax(arr));
		System.out.println("Average: "+array.getArrayAverage(arr));
		
		


		
	}
}
