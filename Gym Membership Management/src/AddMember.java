package com.gym;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.sql.Date;

public class AddMember {

    public static void addMember(Scanner scanner) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Full Name: ");
            String fullName = scanner.nextLine();

            System.out.print("Enter Email: ");
            String email = scanner.nextLine();

            System.out.print("Enter Phone: ");
            String phone = scanner.nextLine();

            System.out.print("Enter Membership Type (Monthly/Yearly): ");
            String membershipType = scanner.nextLine();

            System.out.print("Enter Join Date (DD/MM/YYYY): ");
            String joinDateStr = scanner.nextLine();

            System.out.print("Enter Expiry Date (DD/MM/YYYY): ");
            String expiryDateStr = scanner.nextLine();

            System.out.print("Enter Fee: ");
            int fee = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Status (ACTIVE/INACTIVE): ");
            String status = scanner.nextLine();

            
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date joinDate = new Date(sdf.parse(joinDateStr).getTime());
            Date expiryDate = new Date(sdf.parse(expiryDateStr).getTime());

            String sql = "INSERT INTO members (full_name, email, phone, membership_type, join_date, expiry_date, fee, status) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, fullName);
            stmt.setString(2, email);
            stmt.setString(3, phone);
            stmt.setString(4, membershipType);
            stmt.setDate(5, joinDate);
            stmt.setDate(6, expiryDate);
            stmt.setInt(7, fee);
            stmt.setString(8, status);

            stmt.executeUpdate();
            System.out.println("✅ Member added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
