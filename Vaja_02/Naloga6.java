import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 6. 10. 25
*/
public class Naloga6 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		Naloga6 test = new Naloga6();
		System.out.println(test.pojavitve("testtesttesttesttesttest", "test"));
	}
	
	public int pojavitve(String niz, String podniz) {
			return ponovitve(niz, podniz, 0);
		}
	private int ponovitve(String niz, String podniz, int zac){
		int i = niz.indexOf(podniz, zac);
		if (i == -1)
			return 0;
		return 1 + ponovitve(niz, podniz, i + 1);
	}
}
