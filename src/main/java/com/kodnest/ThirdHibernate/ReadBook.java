package com.kodnest.ThirdHibernate;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ReadBook {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();

        System.out.println("Enter ID to fetch Book_Details");

        Book ref = session.find(Book.class, scan.nextInt());

        System.out.println(ref);

        transaction.commit();

        session.close();
        factory.close();
        scan.close();
    }
}