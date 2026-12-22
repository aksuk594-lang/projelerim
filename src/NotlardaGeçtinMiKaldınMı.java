import java.util.Scanner;

public class NotlardaGeçtinMiKaldınMı {
	static void puanHesaplama(double vize ,double fınal) {
		double ortalama;
		ortalama =(vize *0.4) + (fınal*0.6);
		
		System.out.println("Ortalamanız = " + ortalama);
		
		if (ortalama > 60) {
			System.out.println("Dersi geçtiniz."); 
		}
		else if(ortalama>50) {
			System.out.println("Dersi sorumlu geçtiniz.");
		}
		else {
			System.out.println("Dersten kaldınız.");
		}
	}


	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		double vize,fınal;
		
		for(int i = 1; i < 6; i++) {
			System.out.print(i + ".öğrencinin vize notunu giriniz: ");
			vize = scan.nextDouble();
			System.out.println(i + ". Öğrencinin  final notunu giriniz:");
			fınal = scan.nextDouble();
			puanHesaplama(vize,fınal);
		}

	}

}
