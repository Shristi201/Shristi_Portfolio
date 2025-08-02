package ContactFormCoreJava;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Contact Form ===");
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Project Description: ");
        String project = sc.nextLine();

        Contact contact = new Contact(name, email, project);

        ContactDAO dao = new ContactDAO();
        boolean isSaved = dao.saveContact(contact);

        if (isSaved) {
            System.out.println("Contact saved successfully!");
        } else {
            System.out.println("Failed to save contact.");
        }

        sc.close();
    }
}
