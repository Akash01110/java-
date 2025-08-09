import java.util.*;
public class Vowel{
	public static void main(String[] args){
		char letter;
		Scanner sc = new Scanner(System.in);
		System.out.print("enter a letter:");
		letter = sc.next().charAt(0);
		if (letter=='a' || letter == 'e'||letter=='i' || letter=='o'||letter=='u'||letter=='A'||letter=='E'||letter=='I'||letter=='O'||letter=='U'){
			System.out.println(letter+" " +" is a vowel");
		}else{
			System.out.println(letter+" " +"is not a vowel");
		}
	}
}


		
		
		
		