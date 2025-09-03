package com.gym;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class QueryMembers {
    public static void viewMembers() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

           
            String sql = "SELECT ROW_NUMBER() OVER (ORDER BY id) AS serial_no, " +
                         "id, full_name, email, phone, membership_type, " +
                         "join_date, expiry_date, fee, status " +
                         "FROM members ORDER BY id";
            
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n=== Members in DB ===");

            
            System.out.printf("%-5s %-5s %-20s %-25s %-15s %-12s %-12s %-12s %-8s %-10s%n",
                    "No", "ID", "Full Name", "Email", "Phone",
                    "Type", "Join Date", "Expiry Date", "Fee", "Status");

            System.out.println("-------------------------------------------------------------------------------------------------------------------");

           
            while (rs.next()) {
                System.out.printf("%-5d %-5d %-20s %-25s %-15s %-12s %-12s %-12s %-8d %-10s%n",
                        rs.getInt("serial_no"),
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("membership_type"),
                        rs.getString("join_date"),
                        rs.getString("expiry_date"),
                        rs.getInt("fee"),
                        rs.getString("status"));
            }

            System.out.println("-------------------------------------------------------------------------------------------------------------------");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
