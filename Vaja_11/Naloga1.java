import java.lang.*;
import java.util.*;
import java.io.*;

/**
* Opis: 
* 
* @author maj
* @version 21. 1. 26
*/
public class Naloga1 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - argumenti za registracijo, npr. register -u maj -email maj@maj.si
	*/
	
	public static void main(String[] args) throws Exception{
		new MojProgTen(args);
	}
	
}
class MojProgTen{
	private String uporabnik;
	private String email;
	private int rezultat;
	
	File fr;
	Scanner sc;
	
	public MojProgTen(String[] args) throws Exception{
		fr = new File("/Users/maj/Documents/Documents_synced/Vaje_kastelic_202526/Vaja_11/file.txt");
		sc = new Scanner(fr);
		sc.useDelimiter("[;]");
		if (sc.hasNextLine()) sc.nextLine();
		
		
		if(args[0].equals("registriraj") && args.length != 5){
			for (int i = 1; i < args.length; i++) {
				if (args[i].equals("-u") && i + 1 < args.length) {
					uporabnik = args[i + 1];
				} else if (args[i].equals("-email") && i + 1 < args.length) {
					email = args[i + 1];
				}
			}
			if (uporabnik != null && email != null) {
				register();
			}
		}
		else if(args[0].equals("brisi") && args.length != 5){
			for (int i = 1; i < args.length; i++) {
				if (args[i].equals("-u") && i + 1 < args.length) {
					uporabnik = args[i + 1];
				} else if (args[i].equals("-email") && i + 1 < args.length) {
					email = args[i + 1];
				}
			}
			if (uporabnik != null && email != null) {
				brisi();
			}
		}
		else if(args[0].equals("dodaj") && args.length != 5){
			for (int i = 1; i < args.length; i++) {
				if (args[i].equals("-u") && i + 1 < args.length) {
					uporabnik = args[i + 1];
				} else if (args[i].equals("-rezultat") && i + 1 < args.length) {
					rezultat = Integer.parseInt(args[i + 1]);
				}
			}
			if (uporabnik != null) {
				dodaj(rezultat);
			}
		}
		else if(args[0].equals("top10")){
			if(args.length > 1){
				if(args[1].equals("-o")){
					if(args[3].equals("-t")){
						print(args[4], args[2]);
					}
					else{
						print("datoteka", args[2]);
					}
				}
				else{
					return;
				}
			}else{
				print("zaslon","");
			}
		}
		
		
	}
	public void register() throws Exception{
		while(sc.hasNextLine()){
			String[] s = sc.nextLine().split(";");
			if(s[0].equals(uporabnik) || s[1].equals(email)) return;
		}
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(fr, true))) {
					bw.newLine();
					bw.write(uporabnik + ";" + email);
					bw.write(";;;");
				}
	}
	public void brisi() throws Exception {
		List<String> vrstice = new ArrayList<>();
		sc.close();
		sc = new Scanner(fr);
		while (sc.hasNextLine()) {
			String line = sc.nextLine();
			String[] s = line.split(";");
			if (s.length >= 2 &&
				s[0].equals(uporabnik) &&
				s[1].equals(email)) {
				continue;
			}
			vrstice.add(line);
		}		
		sc.close();
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(fr, false))) {
			for (String l : vrstice) {
				bw.write(l);
				bw.newLine();
			}
		}
	}
	public void dodaj(int novi) throws Exception{
		var list = new ArrayList<String>();
		
		var najden =false;
		sc.close();
		sc=new Scanner(fr);
		list.add(sc.nextLine()); //dodamo header
		
		while(sc.hasNextLine()){
			String line = sc.nextLine();
			String[] s = line.split(";");
			
			if(s[0].equals(uporabnik)){
				najden=true;
				
				int star = Integer.parseInt(s[2]);
				int stIgranj = Integer.parseInt(s[4])+1;
				
				if(novi>star){
					String zdaj = java.time.LocalDateTime.now().toString().replace("T", " ");
					list.add(s[0] + ";" + s[1] + ";" +novi + ";" +zdaj + ";" +stIgranj);
				}else{
					list.add(s[0] + ";" + s[1] + ";" +s[2] + ";" +s[3] + ";" +stIgranj);
				}
				list.add(line);
				
			}
			sc.close();
			if(!najden)return;
			try (BufferedWriter bw = new BufferedWriter(new FileWriter(fr, false))) {
					for (String l : list) {
						bw.write(l);
						bw.newLine();
					}
				}
		}
	}
	public void print(String nacin, String ime) throws Exception{
		class Igralec implements Comparator<Igralec>{
			String ime;
			int rezultat;
			public Igralec(String ime, int rezultat){
				this.ime=ime;
				this.rezultat=rezultat;
			}
			public int compare(Igralec a, Igralec b){
				if (a.rezultat > b.rezultat) return -1;
				else if (a.rezultat == b.rezultat) return 0;
				else return 1;
			}
		}
		var list = new ArrayList<Igralec>();
		sc = new Scanner(fr);
		if(sc.hasNextLine()) sc.nextLine();
		while(sc.hasNextLine()){
			String[] s = sc.nextLine().split(";");
			if (s.length >= 3 && !s[2].isEmpty()) {
				list.add(new Igralec(s[0], Integer.parseInt(s[2])));
			}
		}
		sc.close();
		list.sort(new Igralec("", 0));
		var sublist = new ArrayList<Igralec>();
		for(int i =0;i<10;i++)
			sublist.add(list.get(i));
		
		
		if(nacin == "zaslon"){
			for(int i =0;i<sublist.size();i++)
				System.out.println(i+1+". "+sublist.get(i).ime+", "+sublist.get(i).rezultat);
			return;
		}
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(ime))){
			if (nacin.equals("html")) {
				bw.write("<table border='1'>");
				bw.newLine();
				bw.write("<tr><th>#</th><th>Igralec</th><th>Rezultat</th></tr>");
				bw.newLine();
		
				for (int i = 0; i < sublist.size(); i++) { 
					bw.write("<tr><td>"+i+ 1+ "</td><td>" +sublist.get(i).ime + "</td><td>" +sublist.get(i).rezultat + "</td></tr>");
					bw.newLine();
				}
				bw.write("</table>");
			}
			else if (nacin.equals("xml")) {
				bw.write("<top10>");
				bw.newLine();
				for (int i = 0; i <sublist.size(); i++) {
					bw.write("  <igralec mesto=\"" + (i + 1) + "\">");
					bw.newLine();
					bw.write("    <ime>" + sublist.get(i).ime + "</ime>");
					bw.newLine();
					bw.write("    <rezultat>" + sublist.get(i).rezultat + "</rezultat>");
					bw.newLine();
					bw.write("  </igralec>");
					bw.newLine();
				}
				bw.write("</top10>");
			}
			else {
				// TXT (privzeto)
				for (int i = 0; i < sublist.size(); i++) {
					bw.write((i + 1) + ". " +sublist.get(i).ime + " - " +sublist.get(i).rezultat);
					bw.newLine();
				}
			}
		}
	}
}
