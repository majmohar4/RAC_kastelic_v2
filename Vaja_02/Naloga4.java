import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 6. 10. 25
*/
public class Naloga4 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		int[][] tab = new int[5][5];
		Naloga4 test = new Naloga4();
		test.napolniTab(tab);
		System.out.println(Arrays.deepToString(tab));
	}
	public void napolniTab(int[][] tab){
		napolni(tab, 0, 0);
	}
	private void napolni(int[][] tab, int a, int b){
		if(a>4){
			a=0;
			b++;
		}
		tab[a][b]=1;
		if(a!=4 || b!=4){	
			napolni(tab, a+1, b);
		}
	}
}
