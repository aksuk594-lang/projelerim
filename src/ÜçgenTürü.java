import java.util.Scanner;

public class ÜçgenTürü {

	public static void main(String[] args) {
	  Scanner sc = new Scanner(System.in);
	  
	  System.out.print("1.kenar:");
	  int a = sc.nextInt();
	  System.out.print("2.kenar:");
	  int b = sc.nextInt();
	  System.out.print("3.kenar:");
	  int c = sc.nextInt();
	  
	  
	  if(a + b>c && a + c>b && b + c>a) {
		  if(a==b && b==c) {
			  System.out.println("Bu bir EŞKENAR üçgendir.");
		  }else if (a==b || a==c ||b==c) {
			  System.out.println("Bu bir İKİZKENAR üçgendir.");
		  }else {
			  System.out.println("Bu bir ÇEŞİTKENAR üçgendir.");
		  }
		  
		  
		  if(a*a + b*b == c*c || a*a + c*c ==b*b || b*b + c*c== a*a) {
			  System.out.println("Aynı zamanda DİK üçgendir.");
		   }
		  
	     }else {
	    	 System.out.println("Bu kenarlarla üçgen oluşturulmaz!");
	     }

	}

}