import java.sql.*;
import java.util.Scanner;

public class VegTiffinSystem {
    // Database credentials
    static final String URL = "jdbc:oracle:thin:@localhost:1521:orcl";
    static final String USER = "scott";
    static final String PASS = "tiger";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            
            while(true) {
                printHeader();
                System.out.println("1. Display Menu Card");
                System.out.println("2. Add New Tiffin Item");
                System.out.println("3. Update Pricing");
                System.out.println("4. Search / Delete Item");
                System.out.println("5. Generate Bill (With GST)");
                System.out.println("6. Exit Portal");
                System.out.print("\nChoose an action: ");
                
                int choice = 0;
                try {
                    choice = sc.nextInt();
                } catch(Exception e) {
                    System.out.println("Error: Please enter a valid number.");
                    sc.nextLine(); continue;
                }

                switch(choice) {
                    case 1: showMenu(con); break;
                    case 2: addItem(con); break;
                    case 3: updatePrice(con); break;
                    case 4: searchOrDelete(con); break;
                    case 5: generateBill(con); break;
                    case 6: 
                        System.out.println("System Shutdown. Visit Again!");
                        con.close(); return;
                    default: System.out.println("Invalid choice. Try again.");
                }
            }
        } catch(Exception e) {
            System.out.println("Critical System Error: " + e.getMessage());
        }
    }

    // --- PROFESIONAL METHODS ---

    static void printHeader() {
        System.out.println("\n===========================================");
        System.out.println("       SHRI BALAJI TIFFINS        ");
        System.out.println("===========================================");
    }

    static void showMenu(Connection con) throws Exception {
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM tiffin_menu ORDER BY tiffin_id");
        System.out.println("\nID\tNAME\t\tPRICE\tDESCRIPTION");
        System.out.println("---------------------------------------------------------");
        while(rs.next()) {
            System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t\t" + rs.getDouble(3) + "\t" + rs.getString(4));
        }
    }

    static void addItem(Connection con) throws Exception {
        System.out.print("New Tiffin ID: "); int id = sc.nextInt(); sc.nextLine();
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Price: "); double pr = sc.nextDouble(); sc.nextLine();
        System.out.print("Brief Desc: "); String d = sc.nextLine();

        PreparedStatement ps = con.prepareStatement("INSERT INTO tiffin_menu VALUES(?,?,?,?)");
        ps.setInt(1, id); ps.setString(2, name); ps.setDouble(3, pr); ps.setString(4, d);
        ps.executeUpdate();
        System.out.println("Successfully added to Digital Menu!");
    }

    static void updatePrice(Connection con) throws Exception {
        System.out.print("Enter Tiffin ID: "); int id = sc.nextInt();
        System.out.print("Enter New Rate: "); double rate = sc.nextDouble();
        PreparedStatement ps = con.prepareStatement("UPDATE tiffin_menu SET price=? WHERE tiffin_id=?");
        ps.setDouble(1, rate); ps.setInt(2, id);
        if(ps.executeUpdate() > 0) System.out.println("Price Updated.");
        else System.out.println("ID Not Found.");
    }

    static void searchOrDelete(Connection con) throws Exception {
        System.out.println("1. Search | 2. Delete");
        int sub = sc.nextInt();
        System.out.print("Enter ID: "); int id = sc.nextInt();
        if(sub == 1) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM tiffin_menu WHERE tiffin_id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) System.out.println("Found: " + rs.getString(2));
            else System.out.println("Not Found.");
        } else {
            PreparedStatement ps = con.prepareStatement("DELETE FROM tiffin_menu WHERE tiffin_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Deleted Successfully.");
        }
    }

    static void generateBill(Connection con) throws Exception {
        System.out.print("Tiffin ID: "); int id = sc.nextInt();
        System.out.print("Quantity: "); int qty = sc.nextInt();
        PreparedStatement ps = con.prepareStatement("SELECT price, tiffin_name FROM tiffin_menu WHERE tiffin_id=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if(rs.next()) {
            double base = rs.getDouble(1) * qty;
            double gst = base * 0.05; // 5% GST for Food Service
            System.out.println("\n********** INVOICE **********");
            System.out.println("Item: " + rs.getString(2));
            System.out.println("Base Amount: " + base);
            System.out.println("GST (5%): " + gst);
            System.out.println("Grand Total: " + (base + gst));
            System.out.println("*****************************");
        }
    }
}
