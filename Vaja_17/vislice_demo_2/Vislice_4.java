import java.util.Scanner;
import java.net.URL;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.sql.*;

interface Vir {
    public String getGeslo(int a);
}

class VirBesednjak implements Vir {
    public String getGeslo(int a) {
        String[] besednjak = {"apokalipsa", "nikogršnja zemlja", "bela kava", "str ojnik"};
        for (int i = 0; i < besednjak.length; i++)
            if (besednjak[i].length() == a) return besednjak[i];
        return null;
    }
}

class VirBaza implements Vir {
    public String getGeslo(int a) {
        try {
            Connection conn = Vislice_4.getConn();
            PreparedStatement ps = conn.prepareStatement(
                "SELECT geslo FROM besede WHERE LENGTH(geslo) = ? ORDER BY RAND() LIMIT 1");
            ps.setInt(1, a);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getString("geslo");
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }
}

class VirSiStat implements Vir {
    public String getGeslo(int a) {
        String rval = "";
        try {
            URL url = new URL("https://pxweb.stat.si/SiStatData/api/v1/sl/Data/H232S.px");
            Scanner sc = new Scanner(url.openStream(), "UTF-8").useDelimiter("\\A");
            rval = sc.next();
            sc.close();
        } catch (Exception e) {}
        System.out.println(rval);
        return rval.substring(0, a);
    }
}

class VirDatoteka implements Vir {
    public String getGeslo(int a) {
        String rval = "";
        File datoteka = new File("gesla.txt");
        try {
            Scanner sc = new Scanner(datoteka, "UTF-8").useDelimiter("\\A");
            rval = sc.next();
            System.out.println(rval);
            sc.close();
        } catch (FileNotFoundException e) {}
        return rval.substring(0, a);
    }
}

public class Vislice_4 {

    static Connection conn;

    static Connection getConn() throws Exception {
        if (conn == null || conn.isClosed())
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/vislice", "root", "");
        return conn;
    }

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Dolžina gesla: ");
        int dolzina = Integer.parseInt(sc.nextLine().trim());

        var vir = new VirBaza();
        String geslo = vir.getGeslo(dolzina);
        if (geslo == null) {
            System.out.println("Ni gesla dolžine " + dolzina + " v bazi.");
            sc.close();
            return;
        }
        geslo = geslo.toLowerCase();
        String trenutno = "";
        for (int i = 0; i < geslo.length(); i++) {
            if (geslo.charAt(i) == ' ') { trenutno += " "; continue; }
            if (geslo.charAt(i) == geslo.charAt(0) || geslo.charAt(i) == geslo.charAt(geslo.length() - 1))
                trenutno += geslo.charAt(i);
            else
                trenutno += "_";
        }

        int poskusi = 10;

        while (poskusi > 0 && trenutno.compareTo(geslo) != 0) {
            System.out.println("\nBeseda: " + trenutno + " (Še " + poskusi + " poskusov)");
            System.out.print("Črka: ");
            String vnos = sc.nextLine().toLowerCase();

            if (vnos.isEmpty()) continue;
            char crka = vnos.charAt(0);

            if (geslo.indexOf(crka) >= 0) {
                String novoStanje = "";
                for (int i = 0; i < geslo.length(); i++) {
                    if (geslo.charAt(i) == crka) novoStanje += crka;
                    else novoStanje += trenutno.charAt(i);
                }
                trenutno = novoStanje;
            } else {
                System.out.println("Napačno!");
                poskusi--;
            }
        }

        boolean zmaga = trenutno.compareTo(geslo) == 0;
        if (zmaga) System.out.println("Zmaga! Beseda je: " + geslo);
        else System.out.println("Obup! Beseda je bila: " + geslo);

        posodobiStatistiko(geslo, zmaga);
        izpisiStatistiko();

        sc.close();
    }

    static void posodobiStatistiko(String geslo, boolean zmaga) {
        try {
            Connection c = getConn();
            ResultSet rs = c.createStatement().executeQuery(
                "SELECT id FROM besede WHERE geslo='" + geslo + "'");
            if (rs.next()) {
                int id = rs.getInt("id");
                PreparedStatement ps = c.prepareStatement(
                    "UPDATE besede SET zadnja_uporaba = CURRENT_TIMESTAMP, " +
                    "st_uporab = st_uporab + 1, " +
                    "uspesni_poskusi = uspesni_poskusi + ? WHERE id = ?");
                ps.setInt(1, zmaga ? 1 : 0);
                ps.setInt(2, id);
                ps.executeUpdate();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    static void izpisiStatistiko() {
        try {
            Connection c = getConn();
            ResultSet rs = c.createStatement().executeQuery(
                "SELECT id, geslo, st_uporab, uspesni_poskusi FROM besede WHERE st_uporab > 0");

            ArrayList<int[]> stevilke = new ArrayList();
            ArrayList<String[]> besedila = new ArrayList();

            while (rs.next()) {
                stevilke.add(new int[]{
                    rs.getInt("id"),
                    rs.getInt("st_uporab"),
                    rs.getInt("uspesni_poskusi")
                });
                besedila.add(new String[]{ rs.getString("geslo") });
            }

            // Bubble sort po procentu padajoče
            for (int i = 0; i < stevilke.size() - 1; i++) {
                for (int j = 0; j < stevilke.size() - 1 - i; j++) {
                    double procj  = stevilke.get(j)[2]     * 1.0 / stevilke.get(j)[1];
                    double procj1 = stevilke.get(j+1)[2]   * 1.0 / stevilke.get(j+1)[1];

                    if (procj < procj1) {
                        int[]    tmpS = stevilke.get(j); stevilke.set(j, stevilke.get(j+1)); stevilke.set(j+1, tmpS);
                        String[] tmpB = besedila.get(j);  besedila.set(j,  besedila.get(j+1));  besedila.set(j+1,  tmpB);
                    }
                }
            }

            System.out.println("\n--- STATISTIKA ---");
            System.out.printf("%-5s %-25s %-12s %-18s %-10s%n",
                "ID", "Geslo", "St. uporab", "Uspešni", "% uspešnosti");

            for (int i = 0; i < stevilke.size(); i++) {
                int id       = stevilke.get(i)[0];
                int stUporab = stevilke.get(i)[1];
                int uspesni  = stevilke.get(i)[2];
                String geslo = besedila.get(i)[0];
                double procent = uspesni * 100.0 / stUporab;

                System.out.printf("%-5d %-25s %-12d %-18d %.1f%%%n",
                    id, geslo, stUporab, uspesni, procent);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}