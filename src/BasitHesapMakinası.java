import java.util.Scanner;

public class BasitHesapMakinası {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		System.out.print("1.sayı:");
		double s1 = sc.nextDouble();
		System.out.print("İşlem (+ - * /):");
		String islem = sc.next();
		System.out.print("2.sayı:");
		double s2 = sc.nextDouble();
		
		
		switch ( islem) {
			case "+":
				System.out.println("Sonuç:" + (s1+s2));
				break;
			case "-":
				System.out.println("Sonuç:" + (s1-s2));
				break;
			case "*":
			    System.out.println("Sonuç:" + (s1*s2));
			    break;
			case "/":
				if (s2 == 0) {
					System.out.println("Hata: Sıfıra bölme yapılamaz!");
				}else {
					System.out.println("Sonuç:" + (s1/s2));
				}
				break;
		    default:
		    	System.out.println("Geçersiz işlem!");
		}
	}

	public static void main(String[] args) {
		/Başlangic/src/BasitHesapMakinası.java
	}
}
				
				
	 
		
		
		
	