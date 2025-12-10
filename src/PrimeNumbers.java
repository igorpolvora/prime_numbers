import java.util.Locale;
import java.util.Scanner;

public class PrimeNumbers {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int A;
		int B;
		
		A = sc.nextInt();
		B = sc.nextInt();
		
		if (A % B == 0 || B % A == 0) {
			System.out.print("There are multiples");
		} 
		else {
			System.out.print("There aren't multiples");
		}
		
		sc.close();
	}

}
