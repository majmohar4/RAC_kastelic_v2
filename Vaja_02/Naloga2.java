import java.lang.*;
import java.util.*;
import javax.swing.*;

/**
* Opis: 
* 
* @author maj
* @version 3. 10. 25
*/
public class Naloga2 {
	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		Naloga2 test = new Naloga2();
		int[] tab = new int[41];
		System.out.println(test.aliJePalindrom(tab));
		
	}
	public boolean aliJePalindrom(int[] tab){
		return JePalindrom(tab, 0, tab.length-1);
	}
	private boolean JePalindrom(int[] tab, int start, int end){
		if (start >= end) {
			return true;
		}
		if(tab[start]!=tab[end]){
			return false;
		}
		else{
			return JePalindrom(tab, start+1, end-1);
		}
	}
}
