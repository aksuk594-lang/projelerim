import java.util.Scanner;

public class HarfliNotHesaplama {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	
	System.out.print("Vize notu:");
	int vize = sc.nextInt();
	System.out.print("Final notu:");
	int fin = sc.nextInt();
	
	
	if (vize < 0 || vize > 100 || fin < 0 || fin > 100) {
        System.out.println("Geçersiz notgirdiniz!");
    	double ortalama = (vize *40 + fin * 60) / 100.0;
    	System.out.println("Ortalamanız:" + ortalama);
    	
    	if (fin < 50) {
    		System.out.println("KALDI (Final notu 50'nin altında)");
    	} else if (ortalama >= 50) {
    		System.out.println("GEÇTİN");
    	} else {
            System.out.println("KALDI");
    	}
	}
  }

}
