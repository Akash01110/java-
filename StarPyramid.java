import java.util.*;
public class StarPyramid{
	public static void main(String[] args){
		int num;
		Scanner read=new Scanner(System.in);
		System.out.print("enter the height of your pyramid:");
		num=read.nextInt();
		for(int i=num; i>=1; i--){
			for(int space=i; space>=i; space--){
				System.out.print(" ");
			}
			for(int star=i; star<=num; star++){
				System.out.print("*");
			}
				System.out.println();
		}
	}
}