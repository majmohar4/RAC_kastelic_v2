import java.lang.*;
import java.util.*;
import java.io.*;

/**
* Opis: 
* 
* @author maj
* @version 4. 2. 26
*/
public class Naloga1 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) throws Exception{
		//napolni();
		napolniP();
		//najdi(1000);
	}
	public static void napolniP() throws Exception{
		var raf = new RandomAccessFile(new File("prizorisca.txt"), "rw");
		for (int i =0;i<10;i++){
			Prizorisce a = new Prizorisce();
			System.out.println(a.getPostna_st());
			writeP(raf,a);
		}
	}
	public static void napolni() throws Exception{
		var raf = new RandomAccessFile(new File("lokacije.txt"), "rw");
		for (int i =0;i<100;i++){
			Lokacija a = new Lokacija();
			System.out.println(a.postna_st);
			write(raf,a);
		}
	}
	public static void najdi(int stevilka) throws Exception{
		var raf = new RandomAccessFile(new File("lokacije.txt"), "rw");
		raf.seek(0);
		int i=0;
		try {
			while (true) {
				raf.seek(i * Lokacija.size);
				int ps = raf.readInt();
				if (ps == stevilka) {
					byte[] bm = new byte[40];
					raf.read(bm);
					System.out.println(new String(bm, "UTF-16").trim());
					break;
				}
				i++;
				}
			} catch (EOFException e) {
				System.out.println("nismo našl");
			}
	}
	public static void writeP(RandomAccessFile raf, Prizorisce z) throws Exception{
		raf.write(z.getIme());
		raf.write(z.getStevilo());
		raf.writeInt(z.getPostna_st());
		raf.write(z.getMesto());
		raf.write(z.getDrzava());
		raf.write(z.getUlica());
		raf.write(z.getHisna_st());
		
	}
	public static void write(RandomAccessFile raf, Lokacija z) throws Exception{
		raf.writeInt(z.getPostna_st());
		raf.write(z.getMesto());
		raf.write(z.getDrzava());
		raf.write(z.getUlica());
		raf.write(z.getHisna_st());
		
	}
}
class Prizorisce{
	String ime;
	Lokacija lok;
	int st_mest;
	static String[] imena = {"Velika predavalnica", "Računalniški laboratorij", "Športna dvorana", "Mestna knjižnica – čitalnica", "Konferenčna soba A", "Avditorij", "Učilnica 2.12", "Zunanje igrišče", "Multimedijska dvorana", "Sejna soba B"};
	public Prizorisce(){
		lok=new Lokacija();
		this.ime=tipiziraj(imena[(int)(Math.random()*imena.length)], 40);
		this.st_mest=(int)(Math.random()*10)*10;
	}
	public Prizorisce(String ime, int st){
		lok=new Lokacija();
		this.ime=tipiziraj(ime, 40);
		this.st_mest=st;
	}
	public Prizorisce(String ime, int st, String drzava, String mesto, String ulica, String hisna, int postna){
		lok=new Lokacija(drzava, mesto, ulica, hisna, postna);
		this.ime=tipiziraj(ime, 40);
		this.st_mest=st;
	}
	public String tipiziraj(String s, int l){
		return String.format("%-" + l + "s", s);
	}
	public byte[] getIme() throws Exception{
		return java.util.Arrays.copyOf(ime.getBytes("UTF-16"), 40*2);
	}
	public int getStevilo() throws Exception{
		return st_mest;
	}
	public byte[] getDrzava() throws Exception{
		return lok.getDrzava();
	}
	public byte[] getMesto() throws Exception{
		return lok.getMesto();
	}
	public byte[] getUlica() throws Exception{
		return lok.getUlica();
	}
	public byte[] getHisna_st() throws Exception{
		return lok.getHisna_st();
	}
	public int getPostna_st() throws Exception{
		return lok.getPostna_st();
	}
	
}
class Lokacija{
	// drzava_len=20;
	// mesto_len=20;
	// ulica_len=30;
	// hisna_len=5;
	int postna_st;
	String drzava;
	String mesto;
	String ulica;
	String hisna_st;
	public Lokacija(){
		this.drzava=DRZAVE[(int)(Math.random()*DRZAVE.length)];
		this.mesto=MESTA[(int)(Math.random()*MESTA.length)];
		this.ulica=ULICE[(int)(Math.random()*ULICE.length)];
		this.hisna_st=HISNE_ST[(int)(Math.random()*HISNE_ST.length)];
		this.postna_st=POSTNE_ST[(int)(Math.random()*POSTNE_ST.length)];
	}
	public Lokacija(String drzava, String mesto, String ulica, String hisna_st, int postna_st){
		this.drzava=tipiziraj(drzava,20);
		this.mesto=tipiziraj(mesto,20);
		this.ulica=tipiziraj(ulica,30);
		this.hisna_st=tipiziraj(hisna_st,5);
		this.postna_st=postna_st;
	}
	static int[] POSTNE_ST = {1000, 1001, 1002, 1003, 1004,2000, 2001, 2002, 2003, 2004,3000, 3001, 3002, 3003, 3004,4000, 4001, 4002, 4003, 4004,5000, 5001, 5002, 5003, 5004};
	static String[] DRZAVE = {"Slovenija", "Avstrija", "Italija", "Nemcija", "Hrvaška"};
	String[] MESTA = {"Ljubljana", "Maribor", "Celje", "Kranj", "Koper","Novo mesto", "Murska Sobota", "Ptuj", "Jesenice", "Nova Gorica","Trbovlje", "Velenje", "Kamnik", "Domžale", "Škofja Loka","Ajdovščina", "Postojna", "Sežana", "Ilirska Bistrica", "Kočevje"};
	String[] ULICE = {"Glavna ulica", "Cankarjeva ulica", "Prešernova ulica","Trubarjeva ulica","Gregorčičeva ulica","Partizanska cesta", "Slovenska cesta","Dunajska cesta", "Celovška cesta", "Šmartinska cesta"	};
	String[] HISNE_ST = {"1", "2", "3", "4", "5","10", "12", "15", "20", "25","30", "35", "40","45", "50","5A", "7B", "12C", "18D", "22E"};
	public static int size=(20*2)+(20*2)+(30*2)+(5*2)+4;
	
	public String tipiziraj(String s, int l){
		return String.format("%-" + l + "s", s);
	}
	public byte[] getDrzava() throws Exception{
		return java.util.Arrays.copyOf(drzava.getBytes("UTF-16"), 20*2);
	}
	public byte[] getMesto() throws Exception{
		return java.util.Arrays.copyOf(mesto.getBytes("UTF-16"), 20*2);
	}
	public byte[] getUlica() throws Exception{
		return java.util.Arrays.copyOf(ulica.getBytes("UTF-16"), 30*2);
	}
	public byte[] getHisna_st() throws Exception{
		return java.util.Arrays.copyOf(hisna_st.getBytes("UTF-16"), 5*2);
	}
	public int getPostna_st() throws Exception{
		return postna_st;
	}
	
}
