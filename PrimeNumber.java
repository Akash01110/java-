import java.util.*;
public class PrimeNumber{
	public static void main(String[] args){
		int num;
		int count=0;
		Scanner read=new Scanner(System.in);
		System.out.print("enter a num(starting from 2):");
		num=read.nextInt();
		for(int i=2; i<=num; i++){
			for(int j=1; j<=i; j++){
				if(i%j==0){
					count+=1;
				}else{
				}
			}
			if(count>2){
				count=0;
			}else{
				System.out.println(i);
				count=0;
			}
		}
	}
}		