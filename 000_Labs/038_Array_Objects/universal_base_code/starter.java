/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Warrior[] y=new Warrior[100];
		Wizard[] x=new Wizard[100];
		for(int i=0;i<100;i++){
		y[i]=new Warrior();
		x[i]=new Wizard();
		}
		int Widie=0;
		int Wodie=0;
		for(int z=0;z<100;z++){
		while(!y[z].isDead()&&!x[z].isDead()){
		y[z].attack(x[z]);
		x[z].attack(y[z]);
		}
		if(y[z].isDead()){
				Wodie++;
			}
			if(x[z].isDead()){
				Widie++;
			}
		}
		int left1=0;
		int left2=0;

		left1=100-Wodie;
		left2=100-Widie;

		if(Wodie<Widie){
		System.out.println("Warriors won with "+left2+" left");
		}else{
		System.out.println("Wizards won with "+left1+" left");
		}
		}
	 }
