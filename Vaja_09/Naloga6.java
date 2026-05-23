import java.lang.*;
import java.util.*;
import java.io.*;

/**
* Opis: 
* 
* @author maj
* @version 10. 1. 26
*/
public class Naloga6 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		var list = new LinkedList<String>();
		File file=new File("/Users/maj/Documents/Documents_synced/Vaje_kastelic_202526/Vaja_09/test.java");
		try{
			Scanner sc=new Scanner(file);
			String beseda;
			sc.useDelimiter("[.?!]+");
			while (sc.hasNext()) {
				list.add(sc.next());
			}
		}catch (FileNotFoundException e){
			System.out.println("file not found");
		}
		
		for(int i=0;i<3;i++){
			System.out.println(list.get((int)(Math.random()*list.size())));
		}
	}
}
