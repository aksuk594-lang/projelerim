
public class ForArmstrongSayi {

	public static void main(String[] args) {
		int temp,birler,onlar,yüzler;
		for(int i = 100; i <=90000; i++) {
			temp = i;
			
			
			birler = temp % 10;
			temp /= 10;
			
			
			onlar = temp % 10;
			temp /= 10;
			
			
			yüzler = temp % 10;
			temp /= 10;
			
			
			int toplam = (birler*birler*birler) + (onlar*onlar*onlar) + (yüzler*yüzler*yüzler);
			
			if (toplam == i) {
				System.out.println(i + " bir Asmtrong sayıdır.");
			}
			
			
			
		}
		
		
		

	}

}
