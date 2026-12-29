package com.kodnest.ThirdHibernate;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteBook {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        System.out.println("Enter ID to delete Book :");
        int id = scan.nextInt();
        Book ref = session.find(Book.class, id);

        if (ref != null) {
            session.remove(ref);
            System.out.println("Book deleted successfully...");
        } else {
            System.out.println("Book not found.....");
        }

        transaction.commit();
        session.close();
        factory.close();
        scan.close();
    }
}
