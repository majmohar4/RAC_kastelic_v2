import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 29. 11. 25
*/
public class test2 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		char c = 'A';
		while(true){
			synchronized(Th.class){
				if(Th.zdaj>=100)break;
				Th a = new Th(c);
				a.start();
				c+=1;
			}
		}
		System.out.println();
		System.out.println("Vse skupaj: "+Th.st+" niti.");
	}
}
class Th extends Thread{
	public volatile static int zdaj=0;
	public volatile static int st=0;
	private char c;
	public Th(char c){
		super(c+"");
		this.c=c;
	}
	public static synchronized void inc(){
		zdaj++;
		st++;
	}
	public static synchronized void dec(){
		zdaj--;
	}
	@Override
	public void run(){
		inc();
		for(int i=0;i<5555;i++)
			System.out.print(c);
		//dec();
		
		boolean zadnja;
				synchronized (Th.class) {
					dec();
					zadnja = (zdaj == 0);
				}
		
				if (zadnja) {
					System.out.println("\nSkupaj niti: " + st);
				}
	}
}
