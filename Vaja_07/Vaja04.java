import java.lang.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
* Opis: 
* 
* @author maj
* @version 29. 11. 25
*/
public class Vaja04 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		char c = 'A';
		while(true){
			synchronized(Th.class){
				if(Th.zdaj.get()>=100)break;
				Th a = new Th(c);
				a.start();
				c+=1;
			}
		}
	}
}
class Th extends Thread{
	public static AtomicInteger zdaj = new AtomicInteger(0);
	public static AtomicInteger st   = new AtomicInteger(0);
	
	
	private char c;
	public Th(char c){
		super(c+"");
		this.c=c;
	}
	@Override
	public void run(){
		zdaj.incrementAndGet();
		st.incrementAndGet();
		for(int i=0;i<5555;i++)
			System.out.print(c);
		
		boolean zadnja = (zdaj.decrementAndGet() == 0);
		if (zadnja) {
			System.out.println("\nSkupaj niti: " + st);
		}
	}
}
