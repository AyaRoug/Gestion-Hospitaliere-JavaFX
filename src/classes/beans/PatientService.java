/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classes.beans;


import fichiershibernate.NewHibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
import org.hibernate.Query;

/**
 *
 * @author pc
 */
public class PatientService {
    

    public void addPatient(Patient p) {
        Session session = NewHibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public void updatePatient(Patient p) {
        Session session = NewHibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public void deletePatient(int id) {
        Session session = NewHibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Patient p = (Patient) session.get(Patient.class, id);
            if (p != null) session.delete(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public List<Patient> getAllPatients() {
        Session session = NewHibernateUtil.getSessionFactory().openSession();
        try {
            Query q = session.createQuery("FROM Patient");
            return q.list();
        } finally {
            session.close();
        }
    }

    public Patient getPatientById(int id) {
        Session session = NewHibernateUtil.getSessionFactory().openSession();
        try {
            return (Patient) session.get(Patient.class, id);
        } finally {
            session.close();
        }
    }

    public List<Patient> rechercherParNomOuPrenom(String motCle) {
        Session session = NewHibernateUtil.getSessionFactory().openSession();
        try {
            Query q = session.createQuery(
                "FROM Patient WHERE nom LIKE :mc OR prenom LIKE :mc");
            q.setParameter("mc", "%" + motCle + "%");
            return q.list();
        } finally {
            session.close();
        }
    }

  
}
