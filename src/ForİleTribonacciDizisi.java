import java.util.Arrays;

public class ForİleTribonacciDizisi {

	public static void main(String[] args) {
int [] dizi = new int[10];
dizi[0] = 0;
dizi[1] = 1;
dizi[2] = 1;

for (int i = 3; i< dizi.length; i++) {
	dizi[i] = dizi[i -1] + dizi[i-2] + dizi[i-3];
}
System.out.println("Tribonacci Dizisinin 10 Terimi:");
System.out.println(Arrays.toString(dizi));


	}

}
