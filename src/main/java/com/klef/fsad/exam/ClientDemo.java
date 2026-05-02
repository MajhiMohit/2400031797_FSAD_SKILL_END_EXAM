package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // ✅ Insert using persistent object
        Ticket t1 = new Ticket(1, "Bug Fix", new Date(), "Open");
        session.persist(t1);

        Ticket t2 = new Ticket(2, "Feature Add", new Date(), "Pending");
        session.persist(t2);

        // ✅ FIXED HQL (use ?1 ?2 ?3)
        String hql = "update Ticket set name = ?1, status = ?2 where id = ?3";

        Query<?> query = session.createQuery(hql);

        // ✅ FIXED parameters (start from 1, not 0)
        query.setParameter(1, "Updated Ticket");
        query.setParameter(2, "Closed");
        query.setParameter(3, 1);

        int result = query.executeUpdate();
        System.out.println("Rows updated: " + result);

        tx.commit();
        session.close();
    }
}