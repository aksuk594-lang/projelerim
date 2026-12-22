import java.util.Random;

public class ZarAtma {

	public static void main(String[] args) {
int zar1,zar2,deneme=1;
Random random = new Random();
while (true) {
	zar1 = random.nextInt(6)+1;
	zar2 = random.nextInt(6)+1;
	if(zar1==6 && zar2==6) {
		System.out.println("___________________ \nBilgisayar " +deneme+" deneme yaparak zarları 6-6 atmayı başardı.");
		break;
	}
	else {
		System.out.println(deneme+ " .Deneme\nAtılan İlk Zar:"+ zar1+"\tAtılan ikinci zar:"+zar2);
	}

	deneme++;
	
	}
	

	}

}
