import java.util.Scanner;

public class NotOrtalamasıEnYüksekVeEnDüşük {

	public static void main(String[] args) {
		Scanner giris = new Scanner(System.in);
		int toplam = 0, enYuksek = 0, enDusuk = 100;
		
		
		for(int i = 1; i<=5; i ++) {
			System.out.print(i + ".not:");
			int not = giris.nextInt();
			toplam = toplam + not;
			if(not > enYuksek) {
				enYuksek = not;
			}
			if(not < enDusuk) {
				enDusuk = not;
			}
				
			}
		System.out.println("Ortalama = " + (double)toplam / 5);
		System.out.println("En yuksek = " + enYuksek);
		System.out.println("En dusuk =" + enDusuk);
		}
}
