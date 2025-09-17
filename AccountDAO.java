package dao;
import db.DBConnection;
import model.Account;
import java.sql.*;
import java.util.*;

public class AccountDAO {

    public void createAccount(Account account) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO accounts(name, balance) VALUES(?, ?)")) {
            ps.setString(1, account.getName());
            ps.setDouble(2, account.getBalance());
            ps.executeUpdate();
            System.out.println("Account created successfully!");
        } catch (Exception e) {
            System.out.println(" Error creating account: " + e.getMessage());
        }
    }

    public List<Account> getAllAccounts() {
        List<Account> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM accounts")) {
            while (rs.next()) {
                list.add(new Account(
                        rs.getInt("accNo"),
                        rs.getString("name"),
                        rs.getDouble("balance")
                ));
            }
        } catch (Exception e) {
            System.out.println(" Error fetching accounts: " + e.getMessage());
        }
        return list;
    }

    public void updateBalance(int accNo, double newBalance) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE accounts SET balance=? WHERE accNo=?")) {
            ps.setDouble(1, newBalance);
            ps.setInt(2, accNo);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println(" Balance updated!");
            else System.out.println(" Account not found!");
        } catch (Exception e) {
            System.out.println(" Error updating account: " + e.getMessage());
        }
    }

    public void deleteAccount(int accNo) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "DELETE FROM accounts WHERE accNo=?")) {
            ps.setInt(1, accNo);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println(" Account deleted!");
            else System.out.println(" Account not found!");
        } catch (Exception e) {
            System.out.println(" Error deleting account: " + e.getMessage());
        }
    }
}
