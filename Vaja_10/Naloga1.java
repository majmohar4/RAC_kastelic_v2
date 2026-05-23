import java.lang.*;
import java.util.*;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.FileNotFoundException;


/**
* Opis: 
* 
* @author maj
* @version 13. 1. 26
*/
public class Naloga1 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		Os.napolni();
		Os.zapisiHTML("datoteka", Os.llToHtml());
		
	}
	final static class Os{
		public static LinkedList<Os> list = new LinkedList<Os>();
		
		private static String[] ime_t = {"Franc","Marija","Janez","Ana","Andrej","Irena","Ivan","Mojca","Luka","Nina","Žan"}; 
		private static String[] priimek_t = {"Novak", "Horvat", "Kovačič", "Krajnc", "Zupančič", "Kovač", "Potočnik", "Mlakar", "Vidmar", "Kos", "Golob", "Pikl"};
		private String ime,priimek;
		private double dohodek;
		public Os(){
			boolean a = true;
			while (a){
				ime=ime_t[(int)(Math.random()*ime_t.length)];
				priimek=priimek_t[(int)(Math.random()*priimek_t.length)];
				a=false;
				for(Os b : list)
					if(b.getIme().equals(ime) && b.getPri().equals(priimek))
						a=true;
				dohodek=(double)(Math.random()*90090+9100);
			}
			list.add(this);
		}
		public static void napolni(){
			for(int i=0;i<60;i++){
				new Os();
			}
		}
		public String getPri(){
			return priimek;
		}
		public String getIme(){
			return ime;
		}
		public double getDohodek(){
			return dohodek;
		}
		public static String llToHtml(){
				String str = "<table>";
			
				for(Os os : list){
					str += String.format("<tr><td>%s</td><td>%s</td><td>%8.2f</td></tr>", os.getIme(), os.getPri(), os.getDohodek());
				}
				String stil = "<style>table, td, tr{border:1px solid green} table{border-collapse:collapse}</style>";
			
				return str+"</table>"+stil;
			}
		public static void zapisiHTML(String ime, String zapis) {
			try (PrintWriter pw = new PrintWriter(ime + ".html")) {
				pw.print(zapis);
			} catch (FileNotFoundException e) {
			}
		}
	}
}
