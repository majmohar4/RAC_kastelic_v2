import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 6. 10. 25
*/
public class Naloga7 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		Naloga7 test = new Naloga7();
		System.out.println(test.obrni("hello"));
	}
	
	public String obrni(String niz){
		return obrniS(niz, 0);
	}
	private String obrniS(String niz, int i){
		if(i==niz.length()-1)
			return niz.charAt(i)+"";
		String sredina=obrniS(niz, i+1);
		return sredina + niz.charAt(i);
	}
	
	public int obrni(int niz){
		return obrniI(niz, 0);
	}
	private int obrniI(int niz, int sestevek){
		if(niz==0)
			return sestevek;
		return obrniI(niz/10, sestevek*10+niz%10);
	}
}
