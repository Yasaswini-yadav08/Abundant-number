
import java.util.*;
class AbundantNumber
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();//12
		int div=0;//0
        for (int i = 1; i <= n / 2; i++) {//
            if (n % i == 0) {
                div += i;
            }
        }

        if (div > n) {
            System.out.println(n + " is an Abundant Number");
        } else {
            System.out.println(n + " is NOT an Abundant Number");
		}
	}
}
