import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 7. 10. 25
*/
public class Naloga8 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		Naloga8 test = new Naloga8();
		System.out.println(test.najVecjiDeljitelj(48, 23));
	}
	
	public int najVecjiDeljitelj(int a, int b){
		return deljitelj(a, b);
	}
	private int deljitelj(int a, int b){
		if(b==0)
			return a;
		else return deljitelj(b, a%b);
	}
}
