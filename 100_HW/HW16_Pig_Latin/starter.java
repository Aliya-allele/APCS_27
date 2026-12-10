/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;
class starter {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
      System.out.println("Please enter a sentence.");
      String answer=sc.nextLine();

      while(answer.indexOf(" ")!=-1){

         int space=answer.indexOf(" ");

         String word=answer.substring(0,space);

         if((answer.substring(0,1).equals("a")||answer.substring(0,1).equals("e")||answer.substring(0,1).equals("i")||answer.substring(0,1).equals("o")||answer.substring(0,1).equals("u"))){
            System.out.print(word+"-way ");
         }
         else if((!answer.substring(1,2).equals("a")&&!answer.substring(1,2).equals("e")&&!answer.substring(1,2).equals("i")&&!answer.substring(1,2).equals("o")&&!answer.substring(1,2).equals("u"))){
            System.out.print(word.substring(2)+"-"+word.substring(0,2)+"ay ");
         }
         else{
            System.out.print(word.substring(1)+"-"+word.substring(0,1)+"ay ");
         }

         answer=answer.substring(space+1);
      }

      if((answer.substring(0,1).equals("a")||answer.substring(0,1).equals("e")||answer.substring(0,1).equals("i")||answer.substring(0,1).equals("o")||answer.substring(0,1).equals("u"))){
            System.out.println(answer+"-way");
         }
         else if((!answer.substring(1,2).equals("a")&&!answer.substring(1,2).equals("e")&&!answer.substring(1,2).equals("i")&&!answer.substring(1,2).equals("o")&&!answer.substring(1,2).equals("u"))){
            System.out.println(answer.substring(2)+"-"+answer.substring(0,2)+"ay ");
         }
         else{
            System.out.println(answer.substring(1)+"-"+answer.substring(0,1)+"ay ");
         }
      

	}
}
