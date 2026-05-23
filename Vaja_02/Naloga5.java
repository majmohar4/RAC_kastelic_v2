import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 6. 10. 25
*/
public class Naloga5 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		Naloga5 test = new Naloga5();
		System.out.println(test.getPalinder(1232, true));
	}
	public String getPalinder(String niz, boolean sod){
		return makePalinder(niz, sod, 0);
	}
	private String makePalinder(String niz, boolean sod, int i){
		if(i== niz.length() -1){
			if(sod)
				return niz.charAt(i)+""+niz.charAt(i);
			else
				return niz.charAt(i)+"";
		}
		
		String notr = makePalinder(niz, sod, i+1);
		return niz.charAt(i)+notr+niz.charAt(i);
	}
	
	public int getPalinder(int niz, boolean sod){
		return makePalinder(niz, sod, 0);
	}
	private int makePalinder(int niz, boolean sod, int i){
		String nit = Integer.toString(niz);
		return Integer.valueOf(makePalinder(nit, sod, 0));
	}
}
