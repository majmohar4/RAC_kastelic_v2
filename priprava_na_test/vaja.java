/*
RSO4
2024-10-11, rev. okt.2025

Vsebine 3

Izjeme
   - kreiranje in proženje
   - vrste izjem
   - analiza obnašanja posamezne vrste izjem
   - primeri
   
Dve vrsti:
    Exception
	   |
	    - RuntimeException
		
    Exception in izvedene iz exception so t.i. managed
	   primer: IOException, FileNotFoundException, MalformedURLException, ...
    RuntimeException                           unmanaged
	   primer: ArrayIndexOutOfBoundsException, NullPointerException, ...

    kje je štos dveh vrst izjem?
       managed   : morajo se obravnavati (preverjanje na nivoju prevajalnika)
       unmanaged : ni jih nujno obravnavati

 
Ustvarjanje lastne vrste izjeme
    vse izjeme morajo biti ali vrste Exception ali vrste RuntimeException ali ene od njih izvedenih vrst
    vrsta == tip, torej rabimo nov tip
	
    minimalno, pa dovolj:

	class TipIzjeme extends RuntimeException { }
Proženje izjeme   
   za obravnavo:
*/
   
     try{
	    // koda, ki povzroči izjemo
	 }  catch (TipIzjeme e) {               //<----- !!
         //koda servisa izjeme
       } finally {
         }		 
	   
	/* izjemo prestrezamo glede na tip izjeme TipIzjeme, prestrežemo pa objekte vrste TipIzjeme

       ko izjemo prožimo, moramo torej generirati objekt ustreznega tipa

         throw new TipIzjeme();     // aka ustvarimo nov objekt ustreznega tipa	 

Proof:
-------------------------------------------
*/
class MIException extends RuntimeException {}

public class Test01 {
   public static void main(String[] args){
        throw new MIException(); 
   }
}
/*
primer generira izjemo ustreznega tipa. Ker je vrste RuntimeException prevajalnik ni zahteval obravnave, se pa
izvajanje konča na mestu nastopa izjeme.

-----------------
*/
// tale ne 'gre čez prevajalnik'; zahteva se obravna izjeme
class MIException extends Exception {}

public class Test02 {
   public static void main(String[] args){
        throw new MIException(); 
   }
}
/*
--------------- izvedemo obravnavo na mestu, kjer nastopi ....
*/
class MIException extends Exception {}

public class Test03 {
   public static void main(String[] args){
      try{
        throw new MIException();
     } catch (MIException e){
	    System.out.println("je izj.: "+e);
	 }		
   }
}
/*
------------------- ali delegiramo klicočemu ….
*/
class MIException extends Exception {}

public class Test03 {
   public static void main(String[] args) throws MiException {
      try{
        throw new MIException();
     } catch (MIException e){
	    System.out.println("je izj.: "+e);
	 }		
   }
}

/*
---------------------------- bolj realen primer: sprožimo, ko števec preseže 5 ...
*/
class MIException extends Exception {}

public class Test04 {
   public static void main(String[] args){
      try{
	  
	   for(int i=0;i<10;i++)
	    if (i>5)
          throw new MIException();
		System.out.print(i+" ");  
     } catch (MIException e){
	     System.out.println("je izj.: "+e);
	 }		
   }
}

/*-------------------  normalno je mehanizem, ki proži izjemo feature (zmožnost), implementiramo kot funkcijo
-------------------  vrnemo še izjemo v unmanaged
*/
class MIException extends RuntimeException {}

public class Test05 {
   public static void main(String[] args){
      try{
	  
       proziIzjemo();
	   
     } catch (MIException e){
	     System.out.println("je izj.: "+e);
	 }		
   }
   
   static void proziIzjemo(){    // throws? glej v nadaljevanju dalec naprej ..
       for(int i=0;i<10;i++)
	    if (i>5)
          throw new MIException();
		System.out.print(i+" "); 
   }
}

/*zgornja koda ne povzroča problemov, spodnja, kjer je izjema vrste managed pa :
----------------------------
*/

class MIException extends Exception {}

public class Test06 {
   public static void main(String[] args){
      try{
	  
       proziIzjemo();
	   
     } catch (MIException e){
	     System.out.println("je izj.: "+e);
	 }		
   }
   
   static void proziIzjemo(){
       for(int i=0;i<10;i++)
	    if (i>5)
          throw new MIException();
		System.out.print(i+" "); 
   }
}

/*prevajalnik zahteva obravnavo izjeme na mestu, kjer je nastala ali pa delegiranje iz mesta nastanka klicočemu delu
kode:
*/

class MIException extends Exception {}

public class Test07 {
   public static void main(String[] args){
      try{
	  
       proziIzjemo();
	   
     } catch (MIException e){
	     System.out.println("je izj.: "+e);
	 }		
   }
   
   static void proziIzjemo() throws MIException{
       for(int i=0;i<10;i++)
	    if (i>5)
          throw new MIException();
		System.out.print(i+" "); 
   }
}

/*Zakaj lastno izjemo ? Konec koncev bi lahko za vse situacije uporabili Exception (oz. za bolj lene RuntimeException)….
Ugodno postane tedaj, ko za vse primere HOČEMO vedeti, zakaj kdaj in kje kakšna izjema nastane. Tisti zakaj pa je pogojen z
implementacijo rešitve in jasno v Java ni definiran; primer: LetevJeSlaboVpetaVPRimežException, LetveNiVPrimežuException, LetevSeJePriObdelaviZlomilaException, LetevNiSplohException, PrimežaNiException, NičesarNiException, ...
*/