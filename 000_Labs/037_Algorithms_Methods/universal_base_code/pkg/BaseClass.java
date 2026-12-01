/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;


public class BaseClass {

	public void toStringArray(int[] arr){
		for(int i=0;i<arr.length;i++){
			System.out.println(arr[i]);
		}
	}

	public int getArrayAverage(int[] arr) {
		int y=0;
		int w=0;
		int e=0;
		for(int z=0;z<arr.length-1;z++){
			w=arr[y]+arr[y+1];
			y++;
		}
		e=w/arr.length;
		return w;
	}
	public int getArrayMin(int[] arr){
		int min=Integer.MAX_VALUE;
		for(int i=0;i<min;i++){
			if(arr[i]<min){
				min=arr[i];
			}
		}
		return min;
	}
	public int getArrayMax(int[] arr){
		int max=0;
		for(int q=0;q<arr.length;q++){
			if(arr[q]>max){
				max=arr[q];
			}
		}
		return max;
	}
	

}

