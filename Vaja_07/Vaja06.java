import java.lang.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
* Opis: 
* 
* @author maj
* @version 29. 11. 25
*/
public class Vaja06 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		char c = 'a';
		for(int i=0;i<20;i++){
			Th a = new Th(c);
			a.start();
			c+=1;
		}
	}
}
class Th extends Thread{
	public static volatile int st =0;
	private char c;
	public Th(char c){
		super(c+"");
		this.c=c;
	}
	@Override
	public void run(){
		for(int i=0;i<5555;i++){
			synchronized(Th.class){
				System.out.print(c);
				st++;
				if(st>=80){
					System.out.println();
					st=0;
				}
			}
		}
	}
}
