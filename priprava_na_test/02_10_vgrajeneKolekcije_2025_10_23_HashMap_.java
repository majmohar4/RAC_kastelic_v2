/**

Raba kolekcije iz javanskega Collection Framework

(https://docs.oracle.com/javase/8/docs/technotes/guides/collections/overview.html)


cilj: implementacije igre kače :
         kača ima glavo in rep, giblje se v smeri glave. Gibanje je definirano kot:
		    - v smeri gibanja glave je naslednji poziciji nova pozicija glave,
            - iz repa izgubimo zadnji element
		 * gibanje kače je torej obnašanje vrste 

       pri gibanju glava kače lahko naleti na objekt. Določenmi objekti povzročijo:
			- podaljševanje kače: kača se prestavi kot je bilo predhodno opisano, le rep
			  ostane na prejšnji poziciji
			- konec igre, če je objekt take vrste

        elementi kače imajo zaslonsko (ravninsko) pozicijo: kolizijo (trk) glave kače z objektom
        detektiramo s primerjanjem koordinate
        za primerjavo želimo časovnost O(1) ne logaritemske ali celo linearne

  za realizacijo tako izberemo (ne nujno najbolj optimalno) 2 implementaciji kolekcij:

     za kačo    : LinkedList  (uporabimo kot vrsto, queue)
     za objekte : HashMap (zagotavlja iskanje/lookup O(1) )

  ideja: vsakokrat, ko se kača prestavi, pogledamo, če je na koordinati glave kakšen objekt (tu rabimo O(1))

  z LinkedList, ArrayList smo že delali, poglejmo hashmap:
  
  hashmap nima indeksov, kot jih ima tabela, ki tudi omogoča lookup s O(1), elemente identificirajo ključi,
  ki so enolični, struktura ključev je množica (set), kar pomeni, da so enolični (identifikatorji)
  
  torej je potrebno v hashmap  zapisati dve (vrsti) informacije :     < ključ , vrednost >
  
  naslavljanje gre naprej takole:
    naslov-ljanje v tabeli     naslov-ljanje v  hasmap
	   t[4]                          get(4)
	   t[4]=9;                       put(4,9)                          <   4   ,  9  >
	   
   iskanje / get je izvedeno s ključem. Pri nas bo to objekt, ki bo vseboval ravninsko koordinato. Kot
   tak pa mora biti primerljiv. Java za vse tipa, ki jih definira določa primerljivost ( metoda equals?)
   verjetno pa za naše ne zna prav dobro primerjati.   
  


*/

import java.util.*;
//import java.io.Serializable;

/**
 * Write a description of class TestHM here.
 *
 * @mk111 & G4AB veg/2025 
 * @version 2025_10_23
 */
public class TestHM
{
   public void test(){
    
      var o1 = new A(3,4);   
      var o2 = new A(3,4); 
      
      System.out.println( o1.equals(o2) );  // ali je možna primerljivost z equals ? - equals je že overloadan
      
      System.out.println( o1==o2 );         // z opratorjem verjetno ne bo šlo
      
      var hm = new HashMap<A,Integer>();    // hashmap, elementi so <A,Integer>
      
      hm.put(o1,12);                        // v praznega dodamo element
      
      System.out.println( hm.size());       // izpišemo število elementov v hashmap-u
      
      Object o3 = hm.get(o2);               // preskusimo, če je objekt z enakimi koordinatami v kolekciji
	  // Integer o3=hm.get(o2);             // v bistvu je element vrste Integer
	  
      System.out.println(o3);
      
      System.out.println(o1.hashCode()+" "+o2.hashCode());  // primerjamo hash-e obeh objektov
      

      // izpis celotne kolekcije : x-komponento točke iz ključa in vrednost
      //hm iteriramo ali entrySet ali keySet
      for (HashMap.Entry<A, Integer> element : hm.entrySet()) 
          System.out.println((element.getKey()).x + " : " + element.getValue());

   }
}




// za hashmap identifikacijo je potrebno prekriti obe metodi:
// equals mora vrniti true + hasmapa-a obeh morata biti enaka
// 

/*******
*     class A
*     objekt te vrste zagotavlja zapis ravninske koordinate
*     tovrstne objekte naredimo primerljive s stališča testa enakosti 
*       glej obe preobloženi metodo
*/
class A  {
  int x;
  int y;
  
  public A(int x, int y){this.x=x; this.y=y;}
  
  @Override                             // tole je override
  public boolean equals(Object zool){
    A b = (A)zool;
    return (b.x==x && b.y==y);
   }
   
  public boolean equals(A b){           // tole je preobložitev
    return (b.x==x && b.y==y);
   }
    
	
  @Override  
  public int hashCode() {          // naš lasten hashing za koordinato 
      int hash = 7;                // ! -- hashi niso enako dolgi
        hash = 31 * hash + x;
        hash = 31 * hash + y;      //zagotovimo zgolj to, da ista koordinata vedno generira isti hash in da
     return hash;                  //za dve kordinati hash ne more biti enak
    }
}


/*

   Naloga 1
   Ravnina se razteza na [-500,500] . Generirajte 1000 naključnih točk, ki bodo ležale na tej ravnini.
   
   a) Nato naredite 100 poskusov kot:
         generirajte naključno točko v ravnini in preverite, ali je na mestu že ena od predhodno generiranih
	     točk (je to ena od tistih tisočih),
      in izpišite kolikokrat je bilo preverjanje uspešno.	  
   b) kakšna je sprememba v rezultatu, če št. poskusov spremenite prvič na 100000 in drugič na 100000x100000
   
   Naloga 2
   Glede na 1000 točk generiranih v Naloga 1: koliko od teh točk je takih, da ima x koordinato na premici
   x=N. Spišite metodo z argumentom N, ki bo vrnila ugotovite (št. ustreznih točk).
   


*/