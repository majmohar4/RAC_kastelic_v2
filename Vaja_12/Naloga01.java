import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 28. 1. 26
*/
public class Naloga01 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		var list = new ArrayList<Long>();
		long min=Long.MAX_VALUE;
		long index=-1;
		for(long i =0;i<60000000L;i++){
			long a =(long)(Math.random()*Long.MAX_VALUE);
			list.add(a);
			if(a<min){
				min=a;
				index=i;
			}
		}
		list.sort( (a, b) -> { return -1 * b.compareTo(a); } );
		System.out.println("najmanjši je bil "+index); 
		System.out.println("stevilo "+min);
	}
}
