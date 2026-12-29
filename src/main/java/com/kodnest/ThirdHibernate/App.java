package com.kodnest.ThirdHibernate;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Book_name, price, author and publisher");
        Book book = new Book(scan.next(), scan.nextInt(), scan.next(), scan.next());

        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");
        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(book);

        transaction.commit();

        session.close();
        factory.close();
        scan.close();
    }
}