import java.lang.*;
import java.util.*;
import javax.naming.ldap.*;

/**
* Opis: 
* 
* @author maj
* @version 7. 10. 25
*/
public class Naloga01 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		long x=4566;
		long y=2374;
		
		Naloga01 objekt = new Naloga01();
		long rezultat = objekt.zmnozi(x,y);
		System.out.println(rezultat);
	}
	
	public long zmnozi(long x, long y){
		if (x < 10 || y < 10) {
			return x * y;
		}
		int dolzina = Math.max(Long.toString(x).length(), Long.toString(y).length());
		int pol = dolzina / 2;
		
		long zgornjiX = x/ (long)Math.pow(10, pol);
		long spodnjiX = x% (long)Math.pow(10,pol);
		
		long zgornjiY = y/(long)Math.pow(10,pol);
		long spodnjiY = y%(long)Math.pow(10, pol);
		
		long ac = zmnozi(zgornjiX, zgornjiY);
		long bd = zmnozi(spodnjiX, spodnjiY);
		
		long ab_cd = zmnozi((zgornjiY+spodnjiY), (spodnjiX+zgornjiX));
		
		return (ac*(long)Math.pow(2, dolzina)+ab_cd*(long)Math.pow(10, pol)+bd);
		
	}
}
