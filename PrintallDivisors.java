package basics;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrintallDivisors {
	public static List<Integer> getDivisors(int n){
		ArrayList<Integer> res= new ArrayList<>();
		for(int i=1;i*i<=n;i++) {
			if(n%i==0) {
				res.add(i);
				if(n/i!=i) {
					res.add(n/i);
				}
			}
			
			
			
		}
		return res;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		System.out.print(getDivisors(n));
		

	}

}
