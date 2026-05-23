import java.lang.*;
import java.util.*;
import java.io.*;

/**
* Opis: 
* 
* @author maj
* @version 17. 12. 25
*/
public class Naloga02 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	
	public static void main(String[] args) {
		HashMap<String,Integer> wordMap = new HashMap<String,Integer>();
		File file=new File("/Users/maj/Documents/Documents_synced/Vaje_kastelic_202526/Vaja_09/test.java");
		try{
			Scanner sc=new Scanner(file);
			String beseda;
			while (sc.hasNext()) {
				beseda=sc.next().toLowerCase().replaceAll("[^a-zA-ZČčĆćŽžĐđŠš]+", "");
				wordMap.put(beseda, wordMap.getOrDefault(beseda,0)+1);
			}
		}catch (FileNotFoundException e){
			System.out.println("file not found");
		}
		for(HashMap.Entry<String,Integer> e :wordMap.entrySet())
			System.out.println("'"+e.getKey()+"' se ponovi: "+e.getValue());
	}
}
