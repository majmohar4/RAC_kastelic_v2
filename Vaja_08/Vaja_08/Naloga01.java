import java.util.Queue;
import java.util.LinkedList;


public class Naloga01 {
    public static void main(String[] args){
        var c = new Cesta(1450.0);
        Thread t = new Thread( ()-> {
            boolean a = true;
            while(a){
                a=c.add();
            }
            System.out.println("st vozil: "+c.dolzina());
        });
        //t.start();
        var n = new Naloga03();
        n.a.start();
        n.b.start();
        
        
    }
}
class Naloga03{
    final Cesta trzaska = new Cesta(1450.0);
    Th_z a = new Th_z(1.0);
    Th_k b = new Th_k(4.0);
    
    class Th_k extends Thread{
        double d;
        public Th_k(double d){
            super();
            if(d<4.8 && d >=0.1)
                this.d=d;
            else this.d=2.0;
        }
        public void run(){
            while (!Th_z.konec) {
                if (trzaska.prazna()) break;
                trzaska.remove();
                try {
                    sleep((long) (d * 1000));
                } catch (InterruptedException ignored) {}
            }
            System.out.println("st vozil: "+trzaska.dolzina());
        }
    }
    class Th_z extends Thread{
        static volatile boolean konec=false;
        double d;
        public Th_z(double duration){
            super();
            if(duration<4.8 && duration >=0.1)
                d=duration;
            else this.d=1.0;
        }
        @Override
        public void run(){
            while (!konec) {
                konec = !trzaska.add();
                try {
                    sleep((long) (d * 1000));
                } catch (InterruptedException ignored) {}
            }
        }
    }
}
class Vozilo {
    public double d;
    public double razdalja;
    
    public Vozilo(){
        if((int)(Math.random()*1000)<3)
            d=(double)(Math.random()*(12-4.8)+4.8);
        else d=(double)(Math.random()*(4.8-1.5)+1.5);
        
        razdalja = (double)(Math.random()*(2-0.75)+0.75);
    }
    public Vozilo(boolean a){
        if((int)(Math.random()*1000)<3)
            d=(double)(Math.random()*(12-4.8)+4.8);
        else d=(double)(Math.random()*(4.8-1.5)+1.5);
        
        razdalja = 0;
    }
}
class Cesta{
    Queue<Vozilo> cesta = new LinkedList<Vozilo>();
    public static double dolzina=0;
    public static double prostor=0;
    public boolean b=false;
    final double dC;
    public Cesta(double dol){
        this.dC = dol;
    }
    
    public synchronized boolean add(){
        if(cesta.size()==0)
            cesta.add(new Vozilo(true));
        else cesta.add(new Vozilo());
        var temp = cesta.peek();
        dolzina+=temp.d+temp.razdalja;
        prostor+=temp.razdalja;
        if(dolzina>=dC){
            dolzina-=temp.d;
            dolzina-=temp.razdalja;
            prostor-=temp.razdalja;
            cesta.remove();
            return false;
        }
        return true;
    }
    public synchronized void remove(){
        cesta.remove();
        if(cesta.size()==0)b=true;
    }
    public int dolzina(){
        return cesta.size();
    }
    public synchronized boolean prazna() {
        return cesta.isEmpty();
    }
}