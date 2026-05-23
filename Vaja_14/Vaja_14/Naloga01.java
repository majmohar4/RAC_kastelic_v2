import java.lang.*;
import java.util.*;
import java.sql.*;

/**
* Opis: 
* 
* @author maj
* @version 11. 2. 26
*/
public class Naloga01 {

    /**
    * Glavna metoda aplikacije - spisite komentar po svoji meri
    * 
    * @param  arg[0]  - primer parametra glavne funkcije 
    */
    public static void main(String args[]){
            var a = new Naloga01();
            a.test();
    }
    public void test(){
            try{
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/test","root", "");
                Statement s = conn.createStatement();
                String sql = "use bookcollection";
                s.executeUpdate(sql);
                sql="select count(*) from bookcollection.book";
                ResultSet rs = s.executeQuery(sql);  
                if (rs.next()) System.out.println("stevilo knjig: " + rs.getInt(1));  
                
                sql="select count(*) from book where author='Boris Pahor'";
                rs = s.executeQuery(sql);
                if(rs.next()) System.out.println("boris pahor: " +rs.getInt(1));
                
                sql="select title from book where author='Feri Lainšček'";
                System.out.println("Knjige od Ferija Lainščka: ");
                rs=s.executeQuery(sql);
                while(rs.next()){
                    System.out.println(rs.getString(1));
                }
                sql="select id, title, author, qty from book where price<30";
                rs=s.executeQuery(sql);
                System.out.println("knjige cenejše od 30: ");
                while(rs.next()){
                    System.out.println(rs.getInt(1)+", "+rs.getString(2)+", "+rs.getString(3)+", "+rs.getInt(4));
                }
                sql="select count(*) from book where author='Natalija Pavlič'";
                rs=s.executeQuery(sql);
                if (rs.next())System.out.println("V knjiznici obstaja knjiga od Natalije Pavlič: "+(rs.getInt(1)>0));
                
                s.close();
                conn.close();
                }
                catch (Exception sqle)
                {
                        sqle.printStackTrace();
                }   // For MySQL only
    }
}

