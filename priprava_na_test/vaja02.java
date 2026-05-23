import java.lang.*;
import java.util.*;

/**
* Opis: 
* 
* @author maj
* @version 18. 11. 25
*/
public class vaja02 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public static void main(String[] args) {
		var sez = new El("-", new El("*", new El("2"), new El("+", new El("7"), new El("9"))), new El("3"));
		sez.izpisA(sez);
		System.out.println();
		System.out.println(sez.izpisi(sez));
	}
}
class El{
	public String v;
	public El l=null, d=null;
	public El(){}
	public El(String v){
		this.v=v;
	}
	public El(String v, El l, El d){
		this.v=v;
		this.l=l;
		this.d=d;
	}
	public void izpisA(El sez){
		if(sez !=null){
			izpisA(sez.l);
			izpisA(sez.d);
			System.out.print(sez.v);
		}
	}
	public String izpisi(El sez){
		if(sez == null)
			return "";
		if(sez.l==null&&sez.d==null)
			return sez.v;
		return "("+izpisi(sez.l)+sez.v+izpisi(sez.d)+")";
	}
}

class Naloga03{
	public void ponavljajSt(int n, char zn){
		for(int i=0;i<n;i++)
			System.out.print(zn);
		System.out.println();
	}
	public void ovoj(int n, char zn){
		try{
			ponavljajSt(n, zn);
			throw new Izjema03();
		}
		catch(Izjema03 e){
			System.out.println("konec izpisovanja");
		}
	}
}
class Izjema03 extends Exception{}

String metoda(String a, int i){
	if(i==a.length()-1)
		return a.charAt(i)+"";
	return a.charAt(i)+metoda(a,i+1)+a.charAt(i);
}