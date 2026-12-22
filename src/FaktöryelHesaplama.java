import java.util.Scanner;

public class FaktöryelHesaplama {
	public static int carpım(int n) {
		int carpı=1;
		for (int i=1; i<=n; i++)
		{
			carpı*=i;
		}
		return carpı;
	}
    public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Faktöryelini  hesaplamak istediğiniz sayıyı giriniz:");
		
		int n = scanner.nextInt();
		
		int sonuc = carpım(n);
		
		System.out.println("sayının faktöriyeli = " + sonuc);

	}

}
