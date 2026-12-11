package basics;
import java.util.Scanner;

public class AmstrongNumber {
	public static boolean amstrong(int n){
		int x = String.valueOf(n).length();
		int og = n;
		int sum = 0;
		while(n!=0) {
			int digit = n%10;
			sum = (int) (sum +Math.pow(digit, x));
			n=n/10;
			
			
		}
		return og == sum;
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		System.out.print(amstrong(n));
		sc.close();

	}

}
