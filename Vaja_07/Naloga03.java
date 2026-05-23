import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 25. 11. 25
*/
public class Naloga03 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) throws Exception{
		MojRazred clazz = new MojRazred();
		class Rezultat{
			public long v;
		}
		Rezultat a1 = new Rezultat();
		Rezultat a2 = new Rezultat();
		Rezultat a3 = new Rezultat();
		
		Thread a = new Thread(()->{
			
			System.out.println("Ime niti: " + Thread.currentThread().getName());
			System.out.println("ID niti: " + Thread.currentThread().getId());
			long m = 10000+(long)(Math.random()*(Integer.MAX_VALUE-10000));
			System.out.println("število: "+m);
			a1.v=clazz.vsota(m);
		});
		Thread b = new Thread(()->{
			
			System.out.println("Ime niti: " + Thread.currentThread().getName());
			System.out.println("ID niti: " + Thread.currentThread().getId());
			long m = 10000+(long)(Math.random()*(Integer.MAX_VALUE-10000));
			System.out.println("število: "+m);
			a2.v=clazz.vsota(m);
		});
		Thread c = new Thread(()->{
			
			System.out.println("Ime niti: " + Thread.currentThread().getName());
			System.out.println("ID niti: " + Thread.currentThread().getId());
			long m = 10000+(long)(Math.random()*(Integer.MAX_VALUE-10000));
			System.out.println("število: "+m);
			a3.v=clazz.vsota(m);
		});
		a.start();
		b.start();
		c.start();
		a.join();
		b.join();
		c.join();
		System.out.print(a1.v+" + "+a2.v+" + "+a3.v+" = ");
		System.out.println(clazz.vsota2(a1.v,a2.v,a3.v));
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
	public long vsota2(long a1, long a2, long a3){
		long vsota = a1;
		try {
			vsota = Math.addExact(vsota,a2);
			vsota = Math.addExact(vsota,a3);
		} catch (ArithmeticException e) {
			return Long.MAX_VALUE; 
		}
	return vsota;
	}
}
	