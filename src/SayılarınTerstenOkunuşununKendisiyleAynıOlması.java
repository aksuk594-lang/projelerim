import java.util.Arrays;
import java.util.Scanner;

public class SayılarınTerstenOkunuşununKendisiyleAynıOlması {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Bir sayı giirin:");
		int sayi = scanner.nextInt();
		
	if(sayi == 0) {
		System.out.println("Basamklar: [0] -> Palindromdur.");
		scanner.close();
		return;
		}
		int gecici = sayi,basamakSayisi = 0;
		while (gecici > 0) {
			gecici /= 10;
			basamakSayisi++;
		}
		
		int []basamaklar = new int[basamakSayisi];
		gecici = sayi;
		for (int i = basamakSayisi - 1; i>=0; i--) {
			basamaklar[i] = gecici% 10;
		    gecici /= 10;
		}
		
		boolean palindrom = true;
		for (int i = 0; i< basamakSayisi / 2; i++) {
			if (basamaklar[i] != basamaklar[basamakSayisi - 1-i]) {
			palindrom = false;
			break;
		}

	}
	System.out.println("Basamaklar: " + Arrays.toString(basamaklar));
	System.out.println(palindrom? "Sayı palindromdur(tersten okunuşu aynı).": "Sayı palindrom değildir.");
	scanner.close();
   }
	

}
