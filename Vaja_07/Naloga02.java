import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 25. 11. 25
*/
public class Naloga02 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) throws Exception{
		MojRazred clazz = new MojRazred();
		
		Thread a = new Thread(()->{
			
			System.out.println("Ime niti: " + Thread.currentThread().getName());
			System.out.println("ID niti: " + Thread.currentThread().getId());
			long m = (long)(Math.random()*Long.MAX_VALUE);
			System.out.println("število: "+m);
			System.out.println("Vsota je: "+clazz.vsota(m));
		});
		Thread b = new Thread(()->{
			
			System.out.println("Ime niti: " + Thread.currentThread().getName());
			System.out.println("ID niti: " + Thread.currentThread().getId());
			long m = (long)(Math.random()*Long.MAX_VALUE);
			System.out.println("število: "+m);
			System.out.println("Vsota je: "+clazz.vsota(m));
		});
		Thread c = new Thread(()->{
			
			System.out.println("Ime niti: " + Thread.currentThread().getName());
			System.out.println("ID niti: " + Thread.currentThread().getId());
			long m = (long)(Math.random()*Long.MAX_VALUE);
			System.out.println("število: "+m);
			System.out.println("Vsota je: "+clazz.vsota(m));
		});
		a.start();
		a.join();
		b.start();
		b.join();
		c.start();
		c.join();
	}
}
class MojRazred{
	public long vsota(long plus){
		if (plus< 0) {
			return 0;
		}
		long vsota = plus;
		try {
			for (long i = 0; i < plus; i++)
				vsota = Math.addExact(vsota, i);
		} catch (ArithmeticException e) {
			return Long.MAX_VALUE; 
		}
		return vsota;
	}
}
	