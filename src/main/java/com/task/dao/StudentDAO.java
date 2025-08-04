package com.task.dao;

import com.task.model.Student;

import javax.persistence.*;
import java.util.List;

public class StudentDAO {


    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("studentPU");

    public void save(Student student) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(student);
            tx.commit();
            System.out.println("Student saved: " + student.getName());
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

        public void update (Student student){
            EntityManager em = emf.createEntityManager();
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            em.merge(student);
            tx.commit();
            em.close();
        }

        public void delete (Student student){
            EntityManager em = emf.createEntityManager();
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            em.remove(em.merge(student));
            tx.commit();
            em.close();
        }

    public List<Student> getAll() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Student> query = em.createQuery("SELECT s FROM Student s", Student.class);
        List<Student> students = query.getResultList();
        em.close();
        return students;
    }

    public Student findById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Student.class, id);  // returns managed entity
        } finally {
            em.close();
        }
    }

}