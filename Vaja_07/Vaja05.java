import java.lang.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
* Opis: 
* 
* @author maj
* @version 29. 11. 25
*/
public class Vaja05 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		char c = 'a';
		var list = new LinkedList<Th>();
		for(int i=0;i<30;i++){
			synchronized(Th.class){
				if(Th.n)break;
			}
			list.add(new Th(c));
			list.get(i).start();
			c+=1;
		}
		/*for(Th a: list)
		try{
			a.join();
		}catch(Exception e){}
		*/
	}
}
class Th extends Thread{
	public static AtomicInteger zdaj=new AtomicInteger(0);
	public static volatile boolean n =false;
	private char c;
	public Th(char c){
		super(c+"");
		this.c=c;
	}
	@Override
	public void run(){
		zdaj.incrementAndGet();
		for(int i=0;i<55555;i++){
			if(n)break;
			System.out.print(c);
		}
		n=true;
	}
}
