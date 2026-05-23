import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 6. 10. 25
*/
public class Naloga3 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		int tab[] = {1,2,3,4,5,6,1};
		Naloga3 test = new Naloga3();
		System.out.println(test.kjeNajmanjsi(tab));
	}
	public int kjeNajmanjsi(int[] tab){
		return najmanjsi(tab, 0);
	}
	private int najmanjsi(int[] tab, int i){
		if(i==tab.length-1)
			return i;
			
		int min = najmanjsi(tab, i+1);
		if(tab[min] > tab[i])
			return i;
		else
			return min;
	}
}
