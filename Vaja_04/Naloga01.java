import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 20. 10. 25
*/
public class Naloga01 implements Zbirka{

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public El m;
	public El zadnji;
	
	public static void main(String[] args) {
		Naloga01 test = new Naloga01();
		test.m=new El("rabak");
		test.zadnji = test.m;
		
		
		test.dodajPriimek("mohar");
		test.dodajPriimek("homec");
		test.dodajPriimek("držnikar");
		test.dodajPriimek("držnikar");
		test.dodajPriimek("držnikar");
		test.dodajPriimek("držnikar");
		test.dodajPriimek("držnikar");
		test.dodajPriimek("držnikar");
		test.dodajPriimek("držnikar");
		test.dodajPriimek("držnikar");
		test.dodajPriimek("pobsa");
		test.dodajPriimek("držnikar");
		test.dodajPriimek("poba2");
		test.dodajPriimek("poba1");
		test.prikaziZbirko2();
	}
	public void prikaziZbirko1(){
		izpisiClen(m);
	}
	private void izpisiClen(El m){
		System.out.println(m.v);
		if(m.n == null)
			return;
		izpisiClen(m.n);
	}
	public void prikaziZbirko2(){
		pokazi(m);
	}
	private int pokazi(El m){
		if(m.n==null){
			System.out.println(m.v);
			return 0;
		}
		int t =pokazi(m.n);
		if(t<10){
			System.out.println(m.v);
			return t+1;
		}
		else
			return 11;
	}
	
	public void dodajPriimek(String priimek){
		zadnji.n=new El(priimek);
		zadnji=zadnji.n;
	}
}
interface Zbirka{
	public void prikaziZbirko1();
	public void prikaziZbirko2();
	public void dodajPriimek(String priimek);
}
class El{
	String v;
	El n;
	public El(String v){
		this.v = v;
		n=null;
	}
}
