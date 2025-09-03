package com.gym;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class UpdateMember {
    public static void updateMember(Scanner scanner) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter Member ID to update: ");
            int id = Integer.parseInt(scanner.nextLine());

            
            String checkSql = "SELECT * FROM members WHERE id = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setInt(1, id);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                System.out.println("⚠️ No member found with ID " + id);
                return;
            }

            
            String currentName = rs.getString("full_name");
            String currentEmail = rs.getString("email");
            String currentPhone = rs.getString("phone");
            String currentType = rs.getString("membership_type");
            String currentJoin = rs.getString("join_date");
            String currentExpiry = rs.getString("expiry_date");
            int currentFee = rs.getInt("fee");
            String currentStatus = rs.getString("status");

            System.out.println("\n--- Current Details ---");
            System.out.println("Name: " + currentName);
            System.out.println("Email: " + currentEmail);
            System.out.println("Phone: " + currentPhone);
            System.out.println("Membership Type: " + currentType);
            System.out.println("Join Date: " + currentJoin);
            System.out.println("Expiry Date: " + currentExpiry);
            System.out.println("Fee: " + currentFee);
            System.out.println("Status: " + currentStatus);
            System.out.println("-----------------------\n");

            
            System.out.print("Enter new Full Name (leave blank to keep current): ");
            String name = scanner.nextLine();
            if (name.isEmpty()) name = currentName;

            System.out.print("Enter new Email (leave blank to keep current): ");
            String email = scanner.nextLine();
            if (email.isEmpty()) email = currentEmail;

            System.out.print("Enter new Phone (leave blank to keep current): ");
            String phone = scanner.nextLine();
            if (phone.isEmpty()) phone = currentPhone;

            System.out.print("Enter new Membership Type (Monthly/Yearly, leave blank to keep current): ");
            String type = scanner.nextLine();
            if (type.isEmpty()) type = currentType;

            System.out.print("Enter new Join Date (DD/MM/YYYY, leave blank to keep current): ");
            String joinDate = scanner.nextLine();
            if (joinDate.isEmpty()) joinDate = currentJoin;
            else joinDate = new SimpleDateFormat("yyyy-MM-dd")
                    .format(new SimpleDateFormat("dd/MM/yyyy").parse(joinDate));

            System.out.print("Enter new Expiry Date (DD/MM/YYYY, leave blank to keep current): ");
            String expiryDate = scanner.nextLine();
            if (expiryDate.isEmpty()) expiryDate = currentExpiry;
            else expiryDate = new SimpleDateFormat("yyyy-MM-dd")
                    .format(new SimpleDateFormat("dd/MM/yyyy").parse(expiryDate));

            System.out.print("Enter new Fee (leave blank to keep current): ");
            String feeInput = scanner.nextLine();
            int fee = feeInput.isEmpty() ? currentFee : Integer.parseInt(feeInput);

            System.out.print("Enter new Status (ACTIVE/INACTIVE, leave blank to keep current): ");
            String status = scanner.nextLine();
            if (status.isEmpty()) status = currentStatus;

            // Update query
            String sql = "UPDATE members SET full_name=?, email=?, phone=?, membership_type=?, join_date=?, expiry_date=?, fee=?, status=? WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, phone);
            stmt.setString(4, type);
            stmt.setString(5, joinDate);
            stmt.setString(6, expiryDate);
            stmt.setInt(7, fee);
            stmt.setString(8, status);
            stmt.setInt(9, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Member updated successfully!");
            } else {
                System.out.println("⚠️ Update failed!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
