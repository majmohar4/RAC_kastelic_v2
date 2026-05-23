import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 7. 10. 25
*/
public class Naloga9 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		Naloga9 test = new Naloga9();
		System.out.println(test.fakulteta(5));
	}
	public int fakulteta(int n){
		if(n==0) return 1;
		return n*fakulteta(n-1);
	}
}
