import java.util.Scanner;

public class Kademlielektrikfaturası {

	public static void main(String[] args) {
		
		double bedel=0.0;
		double fatura=0.0;

		Scanner giris = new Scanner(System.in);
		
		System.out.print("Tuketim miktarı (kWh):");
		double tuketim = giris.nextDouble();
		
		System.out.print("Ogrenci misiniz? (1:Evet, 0:Hayir):");
		int ogrenci = giris.nextInt();
		
		if (tuketim<0) {
			System.out.println("Hata: Tuketim negatif olamaz!");
		}else if (ogrenci != 0 && ogrenci != 1) {
			System.out.println("Hata: Ogrenci bilgisi 1 veya 0 olmalidir!");
		}else {
			
			
			if (tuketim <= 100) {
				bedel = tuketim * 2;
			}else if (tuketim <= 200) {
				bedel = 100 * 2 + (tuketim -100) * 3;
			}else {
				bedel = 100 * 2 + 100 * 3 + (tuketim - 200) * 5;
			}
			
			if (ogrenci == 1 && tuketim <= 150) {
				bedel = bedel - bedel * 10 / 100;
			}
			fatura = bedel + 25; 
			
			
		    }
	
			System.out.println("Tuketim bedeli :" + bedel + "TL");
		    System.out.println("Hizmet bedeli : 25.0TL");
			System.out.println("Toplam fatura :" + fatura + "TL");
		
	   }

	}


