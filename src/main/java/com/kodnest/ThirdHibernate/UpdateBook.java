package com.kodnest.ThirdHibernate;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateBook {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        System.out.println("Enter ID to Update Book :");
        int id = scan.nextInt();

        scan.nextLine();

        Book book = session.find(Book.class, id);

        if (book != null) {
            System.out.println("Enter new Book_Name :");
            book.setBookName(scan.nextLine());

            System.out.println("Enter the new_Price : ");
            book.setPrice(scan.nextInt());

            scan.nextLine();

            System.out.println("Enter new Author :");
            book.setAuthor(scan.nextLine());

            System.out.println("Enter new Publisher :");
            book.setPublisher(scan.nextLine());

            // no need to call session.update();
            // Hibernate auto_detects changes
        } else {
            System.out.println("Book not FOUND........");
        }

        transaction.commit();

        session.close();
        factory.close();
        scan.close();
    }
}
