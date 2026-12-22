	import   java.util.Random;

public class ElemanDeğiştirme {

	public static void main(String[] args) {
	Random random = new Random();
	int []dizi = new int[10];
	
	for (int i = 0; i<dizi.length; i++) {
		dizi[i] = random.nextInt(41)-20;
		
	}
	System.out.print("önce:");
    for (int i = 0; i<dizi.length; i++) {
    	System.out.print(" "+dizi[i]);
    }
    System.out.println();
    
    int değişen = 0;
    for (int i = 0; i<dizi.length; i++) {
    	if (dizi[i]<0) {
    		dizi[i] = -dizi[i];
    		değişen++;
    	}
    }
    System.out.print("sonra:");
    for(int i = 0; i<dizi.length; i++) {
    	System.out.print(" "+dizi[i]);
    } 
    System.out.println();
    System.out.println(değişen+" eleman değiştirildi.");
	}

}
