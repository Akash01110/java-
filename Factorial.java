import java.util.*;
public class Factorial{
	public static void main(String[] args){
		int num;
		int fact=1;
		Scanner read=new Scanner(System.in);
	        System.out.print("enter a num:");
		num=read.nextInt();
		for(int i=1; i<=num; i++){		
			fact*=i;
		}
			System.out.println("factorial of "+" "+ num +" "+ "is" +" "+fact);
	}
}

