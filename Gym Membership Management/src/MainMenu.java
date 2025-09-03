package com.gym;

import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Gym Membership Management ===");
            System.out.println("1. Add Member");
            System.out.println("2. View Members");
            System.out.println("3. Update Member");
            System.out.println("4. Delete Member");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("⚠️ Invalid input, please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    AddMember.addMember(scanner);
                    break;
                case 2:
                    QueryMembers.viewMembers();
                    break;
                case 3:
                    UpdateMember.updateMember(scanner);
                    break;
                case 4:
                    DeleteMember.deleteMember(scanner);
                    break;
                case 5:
                    System.out.println("👋 Exiting... Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("⚠️ Invalid choice. Try again.");
            }
        }
    }
}
