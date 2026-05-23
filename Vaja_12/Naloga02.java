import java.lang.*;
import java.util.*;

import java.io.*;

/**
* Opis: 
* 
* @author maj
* @version 4. 2. 26
*/
public class Naloga02 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) throws Exception{
		BufferedWriter file = new BufferedWriter(new FileWriter("file1.txt"));
		file.write("poskus 1 \n ");
		file.write(new Date().toString() + "\n\n");
		file.write(String.format("%-20s %-20s %-20s %s%n", "", "pričakovano", "dejanskih", "odstopanje[%]"));
		file.write("-----------------------------------------------------------------------------------\n");
		int pricakovano=0;
		int dejansko=0;
		double odstopanje=0;
		for(int i=1;i<=15;i++){
			int najvec=0;
			var d = new int[10];
			for (int f = 0; f < 10; f++) {
				int dolzina = 1500 + (int)(Math.random() * 1501);
				d[f] = dolzina;
				if (dolzina>najvec) najvec = dolzina;
				try (DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(new FileOutputStream("file" + f + ".bin")))) {
					for (int j = 0; j < dolzina; j++) {
						dos.writeDouble(Math.random() * Double.MAX_VALUE);
					}
				}
			}
			DataInputStream[] dis = new DataInputStream[10];
			boolean[] disAktivna = new boolean[10];
			for (int f = 0; f < 10; f++) {
				dis[f] = new DataInputStream(new BufferedInputStream(new FileInputStream("datoteka" + f + ".bin")));
				disAktivna[f] = true;
			}
			int stevec=0;
			while (true) {
				List<Double> stevilke = new ArrayList<>();
				for (int f = 0; f < 10; f++) {
					if (disAktivna[f]) {
						try {
							stevilke.add(dis[f].readDouble());
						} catch (EOFException e) {
							disAktivna[f] = false;
						}
					}
				}
				if (stevilke.size()== 10) {
					stevilke.sort(Collections.reverseOrder());
					stevec++;
				} else {
					break;
				}
			}
			for (DataInputStream temp : dis) temp.close();
			
			int pricakovano2 = najvec;
			int dejansko2 = stevec;
			double odstopanje2 = Math.abs(pricakovano2 - dejansko2) * 100.0 / pricakovano2;
			
			file.write(String.format("%-20s %-20d %-20d %.2f%n", i + ". izvajanje", pricakovano2, dejansko2, odstopanje2));
			
			pricakovano += pricakovano2;
			dejansko += dejansko2;
			odstopanje += odstopanje2;
		}
		file.close();
	}
}