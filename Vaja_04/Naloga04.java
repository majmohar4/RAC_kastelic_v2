import java.lang.*;
import java.util.*;
import java.awt.Color;

/**
* Opis: 
* 
* @author maj
* @version 21. 10. 25
*/
public class Naloga04 {

	/**
	* Glavna metoda aplikacije - spisite komentar po svoji meri
	* 
	* @param  arg[0]  - primer parametra glavne funkcije 
	*/
	public record RTocka(int x, int y, java.awt.Color barva) {}
	
	LinkedList<RTocka> ll = new LinkedList<RTocka>();
	
	public static void main(String[] args) {
		
		//RTocka r1= new RTocka(3,4,java.awt.Color.red); // konstruktor se generira sam
		//System.out.println(r1.x);                      // lastnosti so finalne in javne                       
		//System.out.println(r1);                        // je Serializable !
		
		
		Naloga04 test = new Naloga04();
		
		test.napolni();
		System.out.println(test.ll);
		test.zavrtiListo();
		System.out.println(test.ll);
		
		System.out.println();
		test.zavriListo2();
		System.out.println(test.ll);
		
		
	}
	public void napolni(){
		int y = 6;
		int x = 5;
		for(int i=0; i<8;i++){
			x+=3;
			ll.add(new RTocka(x,y,Color.YELLOW));
		}
	}
	public void zavrtiListo(){
		for(int i=0; i<8;i++){
			RTocka temp=ll.getFirst();
			ll.removeFirst();
			ll.addLast(temp);
		}
	}
	public void zavriListo2(){
		for(int i=0; i<8;i++){
			RTocka temp=ll.getLast();
			ll.removeFirst();
			var temp2 = new RTocka(temp.x+1, temp.y, Color.RED);
			ll.addLast(temp2);
		}
	}
}
