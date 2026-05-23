import java.lang.*;
import java.util.*;
import java.io.*;

/**
* Opis: 
* 
* @author maj
* @version 11. 2. 26
*/
public class Naloga04 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	static LinkedList<Prizorisce> list= new LinkedList<Prizorisce>();
	public static void main(String[] args) throws Exception{
		//write();
		restore();
	}
	public static void write()throws Exception{
		var dos = new ObjectOutputStream(new FileOutputStream("test.txt"));
		for(int i=0;i<10;i++){
			dos.writeObject(new Prizorisce());
		}
		dos.close();
	}
	public static void restore() throws Exception{
		var ois = new ObjectInputStream(new FileInputStream("test.txt"));
		try{
			while(true){
				Prizorisce a = (Prizorisce) ois.readObject();
				list.add(a);
				System.out.println(a);
			}
		}
		catch (EOFException e){}
	}
}
class Prizorisce implements Serializable{
	String ime;
	Lokacija lok;
	int st_mest;
	static String[] imena = {"Velika predavalnica", "Računalniški laboratorij", "Športna dvorana", "Mestna knjižnica – čitalnica", "Konferenčna soba A", "Avditorij", "Učilnica 2.12", "Zunanje igrišče", "Multimedijska dvorana", "Sejna soba B"};
	public Prizorisce(){
		lok=new Lokacija();
		this.ime=imena[(int)(Math.random()*imena.length)];
		this.st_mest=(int)(Math.random()*10)*10;
	}
	public Prizorisce(String ime, int st){
		lok=new Lokacija();
		this.ime=ime;
		this.st_mest=st;
	}
	public Prizorisce(String ime, int st, String drzava, String mesto, String ulica, String hisna, int postna){
		lok=new Lokacija(drzava, mesto, ulica, hisna, postna);
		this.ime=ime;
		this.st_mest=st;
	}
	public String getIme(){
		return ime;
	}
	public int getStevilo() throws Exception{
		return st_mest;
	}
	public String getDrzava() {
		return lok.getDrzava();
	}
	public String getMesto() {
		return lok.getMesto();
	}
	public String getUlica() {
		return lok.getUlica();
	}
	public String getHisna_st() {
		return lok.getHisna_st();
	}
	public int getPostna_st() {
		return lok.getPostna_st();
	}
	public String toString(){
		return (ime+", "+lok+", stevilo mest: "+st_mest);
	}
	
}
class Lokacija implements Serializable{
	static int[] POSTNE_ST = {1000, 1001, 1002, 1003, 1004,2000, 2001, 2002, 2003, 2004,3000, 3001, 3002, 3003, 3004,4000, 4001, 4002, 4003, 4004,5000, 5001, 5002, 5003, 5004};
	static String[] DRZAVE = {"Slovenija", "Avstrija", "Italija", "Nemcija", "Hrvaška"};
	
	static String[] MESTA = {"Ljubljana", "Maribor", "Celje", "Kranj", "Koper","Novo mesto", "Murska Sobota", "Ptuj", "Jesenice", "Nova Gorica","Trbovlje", "Velenje", "Kamnik", "Domžale", "Škofja Loka","Ajdovščina", "Postojna", "Sežana", "Ilirska Bistrica", "Kočevje"};
	
	static String[] ULICE = {"Glavna ulica", "Cankarjeva ulica", "Prešernova ulica","Trubarjeva ulica","Gregorčičeva ulica","Partizanska cesta", "Slovenska cesta","Dunajska cesta", "Celovška cesta", "Šmartinska cesta"	};
	
	static String[] HISNE_ST = {"1", "2", "3", "4", "5","10", "12", "15", "20", "25","30", "35", "40","45", "50","5A", "7B", "12C", "18D", "22E"};
	public static int size=(20*2)+(20*2)+(30*2)+(5*2)+4;
	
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
		this.drzava=drzava;
		this.mesto=mesto;
		this.ulica=ulica;
		this.hisna_st=hisna_st;
		this.postna_st=postna_st;
	}
	public String tipiziraj(String s, int l){
		return String.format("%-" + l + "s", s);
	}
	public String getDrzava() {
		return drzava;
	}
	public String getMesto() {
		return mesto;
	}
	public String getUlica() {
		return ulica;
	}
	public String getHisna_st() {
		return hisna_st;
	}
	public int getPostna_st(){
		return postna_st;
	}
	public String toString(){
		return ("naslov("+drzava+", "+mesto+", "+ulica+ ", "+hisna_st+")");
	}
}

