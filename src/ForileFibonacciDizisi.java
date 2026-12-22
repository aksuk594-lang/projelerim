import java.util.Arrays;

public class ForileFibonacciDizisi {

	public static void main(String[] args) {
    int[]dizi = new int[20];
    dizi[0]= 0;
    dizi[1]= 1;
    
    for (int i = 2; i<dizi.length; i++) {
    	dizi[i] = dizi[i -1] + dizi[i-2];
    }
    System.out.println("Fibomacci Dizisinin İlk 20 Terimi:");
    System.out.println(Arrays.toString(dizi));
	 }

}
