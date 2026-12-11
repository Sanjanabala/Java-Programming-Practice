package basics;
import java.util.Scanner;


public class fibonnaci {
	public static int fibo(int n) {
		if(n<=1) {
			return n;
		}
		int prev2 = 0;
		int prev1 = 1;
		int current = 0;
		for(int i=2;i<=n;i++) {
			current = prev2 + prev1;
			prev2 = prev1;
			prev1 = current;
			}
		
		return prev1;
		
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		System.out.print(fibo(n));
		sc.close();
		

	}

}
