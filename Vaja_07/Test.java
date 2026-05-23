import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
public class Test {
    public static void main(String[] args) {
        Class<?> clazz = MojRazred.class;

        Method[] methods = clazz.getDeclaredMethods();

        for (Method m : methods) {
            System.out.println("Metoda: " + m.getName());

            Parameter[] params = m.getParameters();
            for (Parameter p : params) {
                System.out.println("  Argument: " + 
                                   p.getType().getName() + " " + 
                                   p.getName());
            }
        }
    }
}
class MojRazred{
    public static int m=3;
    private String s;
    private static String k="Maj";
    public MojRazred(){
        s="sem";
    }
    public String getS(){
        return s;
    }
    public void setS(String s){
        this.s = s;
    }
    public void narediNekaj(int ss, String dou, double maj, boolean kako){
        s="kako";
    }
}
