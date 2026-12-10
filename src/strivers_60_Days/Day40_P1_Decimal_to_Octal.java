package strivers_60_Days;
import java.util.Scanner;
public class Day40_P1_Decimal_to_Octal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int decimal = sc.nextInt();
		int octal = 0;
		int place = 1;
		while(decimal > 0) {
			int rem = decimal % 8;
			octal = octal+place*rem;
			place *=10;
			decimal = decimal / 8;
		}
		System.out.println(octal);
		sc.close();
	}
}