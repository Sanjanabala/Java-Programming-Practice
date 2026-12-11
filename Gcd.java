package basics;
import java.util.Scanner;

public class Gcd {
	public static int gcd(int a,int b) {
		while(a>0 && b>0) {
			if(a>b) {
				a=a%b;
			}
			if(b>a) {
				b=b%a;
			}
			if(a==0) {
				return b;
			}
			
		}
		return a;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		System.out.print(gcd(a,b));
		sc.close();
		

	}

}
