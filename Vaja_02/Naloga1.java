import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 3. 10. 25
*/
public class Naloga1 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		Naloga1 naloga = new Naloga1();
		naloga.izpisi(50,12);
	}
	public void izpisi(int a, int b){
		if(a<b)
			izpisiN(b, a);
		else if(a>b)
			izpisiN(a,b);
	}
	public void izpisiN(int a, int b){
		if(a>b){
			System.out.println(a);
			izpisiN(a-1, b);
		}
	}
}
