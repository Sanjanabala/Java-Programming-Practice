package basics;
import java.util.Scanner;

public class CountDigits {
	public static int count(int n) {
		int cnt = 0;
		while(n!=0) {
			n=n/10;
			cnt++;
		}
		return cnt;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		System.out.print(count(n));
		sc.close();
		
		

	}

}
