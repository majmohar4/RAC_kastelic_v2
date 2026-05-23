import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 20. 10. 25
*/
public class Naloga02 implements Zbirka{

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public El m;
	public El prvi;
	public El zadnji;
	public int index;
	
	public static void main(String[] args) {
		Naloga02 test = new Naloga02();
		
		
		test.dodajPriimek("mohar");
		test.dodajPriimek("homec");
		test.dodajPriimek("aržnikar");
		test.dodajPriimek("bržnikar");
		test.dodajPriimek("vržnikar");
		test.dodajPriimek("cržnikar");
		test.dodajPriimek("držnikar");
		test.dodajPriimek("uržnikar");
		test.dodajPriimek("iržnikar");
		test.dodajPriimek("čržnikar");
		test.dodajPriimek("robsa");
		test.dodajPriimek("xržnikar");
		test.dodajPriimek("yoba2");
		test.dodajPriimek("poba1");
		test.prikaziNaprej();
		System.out.println();
		test.pokazi10();
		System.out.println();
		test.prikaziNazaj();
	}
	public void prikaziNaprej(){
		izpisiClen(prvi);
	}
	private void izpisiClen(El m){
		System.out.println(m.v);
		if(m.n == null)
			return;
		izpisiClen(m.n);
	}
	public void pokazi10() {
		int printed = 0;
		for (int id = index; id > 0 && printed < 10; id--) {
			El t = prvi;
			while (t != null) {
				if (t.id == id) {
					System.out.println(t.v);
					printed++;
					break;
				}
				t = t.n;
			}
		}
	}
	public void prikaziNazaj(){
		nazaj(zadnji);
	}
	private void nazaj(El t){
		if(t.p == null)return;
		System.out.println(t.v);
		nazaj(t.p);
	}
	
	private boolean obstaja(String priimek) {
			El t = prvi;
			while (t != null) {
				if (t.v.equalsIgnoreCase(priimek))
					return true;
				t = t.n;
			}
			return false;
		}
	
	public void dodajPriimek(String priimek) {
			if (obstaja(priimek)) return;
			El novi= new El(priimek, ++index);
		
			if (prvi== null) {
				prvi= zadnji;
				zadnji= novi;
				return;
			}
			if (priimek.compareToIgnoreCase(prvi.v) < 0) {
				novi.n = prvi;
				prvi.p = novi;
				prvi = novi;
				return;
			}
			El t = prvi;
			while (t.n != null && priimek.compareToIgnoreCase(t.n.v) > 0)
				t = t.n;
			novi.n = t.n;
			if (t.n != null) t.n.p = novi;
			t.n = novi;
			novi.p = t;
			if (novi.n == null)
				zadnji = novi;
		}
}
interface Zbirka{
	public void prikaziNazaj();
	public void prikaziNaprej();
	public void pokazi10();
	public void dodajPriimek(String priimek);
}
class El {
	String v;
	El n;
	El p;
	int id;
	
	public El(String v, int id) {
		this.v = v;
		this.id = id;
		n = null;
		p = null;
	}
}
