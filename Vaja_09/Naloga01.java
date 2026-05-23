import java.lang.*;
import java.util.*;
import java.io.*;

/**
* Opis: 
* 
* @author maj
* @version 17. 12. 25
*/
public class Naloga01 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		File file=new File("/Users/maj/Documents/Documents_synced/Vaje_kastelic_202526/Vaja_09/test.java");
		try{
			Scanner sc=new Scanner(file);
			//sc.useDelimiter("\\Z");
			while (sc.hasNext()) {
					System.out.println(sc.next());
				}
		}catch (FileNotFoundException e){
			System.out.println("file not found");
		}
		
	}
}
