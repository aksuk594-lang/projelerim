import java.util.Scanner;

public class GirilenSayınınKaçBasamaklıOlduğuProgrm2 {

	public static void main(String[] args) {
		int x;
		    System.out.println("Girilen sayının kaç basamak olduğunu bulma");
		    System.out.println("Sayı giriniz:");
		    Scanner scanner = new Scanner(System.in);
		          x = scanner.nextInt();
		          
		          if(x<10)
		        	  System.out.println("Sayı 1 basamaklı");
		          else if(x<100)
		        	  System.out.println("Sayı 2 basamaklı");
		          else if(x<1000)
		        	  System.out.println("Sayı 3 basamaklı");
		          else if(x<10000)
		        	  System.out.println("Sayı 4 basamalı");
		          else if(x<100000)
		        	  System.out.println("Sayı 5 basamaklı");
		          else if(x<1000000)
		        	  System.out.println("Sayı 6 basamaklı");
		          else
		        	  System.out.println("Sayı 7 basamaklı veya daha üstü");

	}

}
