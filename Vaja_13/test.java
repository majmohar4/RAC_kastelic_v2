import java.lang.*;
import java.util.*;
import java.io.*;

/**
* Opis: 
* 
* @author maj
* @version 4. 2. 26
*/
public class Naloga01 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) throws Exception{
		var xKraj = new LinkedList<Kraj>();
		var sc = new Scanner(new FileInputStream("obcine.csv"));
		RandomAccessFile raf = new RandomAccessFile("kraji.bin", "rw");
		sc.useDelimiter("\n");
		String ss = sc.next();//header
		while(sc.hasNext()){
			ss=sc.next();
			String[] kosa = ss.split(",");
			System.out.println(kosa[0]);
			xKraj.add(new Kraj(Integer.parseInt(kosa[0]), ss));
			raf.writeInt(Integer.parseInt(kosa[0]));
			raf.writeUTF(kosa[1]);
		}
	}
}
class Kraj
{
	protected int postna_st;
	protected String ime;
	public Kraj(int postna_st, String ime){
		this.postna_st=postna_st;
		this.ime=ime;
	}
}
class Oseba{
	protected int id;
	protected String ime;
	protected String priimek;
	protected int id_kraja;
	public String toString(){
		String ime_kraja = null;
		return "<" + ime + " " + priimek + " " + ime_kraja + ">";
	}
	public Oseba(int id, String ime, String priimek, int id_kraja){
		this.id=id;
		this.ime=ime;
		this.priimek=priimek;
		this.id_kraja=id_kraja;
	}
}
