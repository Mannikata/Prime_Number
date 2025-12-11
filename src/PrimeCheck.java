import java.util.Scanner;

public class PrimeCheck {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		boolean flag = isPrime(n);
		if(flag){
			System.out.println(n + " : is prime");
		}
		else {
			System.out.println(n + " : is not prime");
		}
		

	}

	private static boolean isPrime(int n) {
		boolean b = true;
		for(int i = 2;i<=Math.sqrt(n);i++) {
			if(n % i == 0) {
				b = false;
				break;
			}
			
		}
		return b;
	}

}
