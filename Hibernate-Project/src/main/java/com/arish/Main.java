package com.arish;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static SessionFactory getSessionFactory()
    {
        return new Configuration()
                .addAnnotatedClass(com.arish.Student.class)
                .configure()
                .buildSessionFactory();
    }

    public static void main(String[] args) {
        Student student = new Student();
        student.setRollNo(5);
        student.setsName("Mayank");
        student.setsAge(25);

        //removeStudent(4);
        System.out.println(addStudent(student));

        }

        public static Student addStudent(Student student)
        {
            SessionFactory sf = getSessionFactory();
            Session session = sf.openSession();

            Transaction transaction = session.beginTransaction();
            session.persist(student);//can use save but is deprecated
            transaction.commit();
            session.close();
            sf.close();
            return student;

        }
        public static Student getStudent(int id)
        {
            SessionFactory sf = getSessionFactory();
            Session session = sf.openSession();
            Student student =  session.get(Student.class,id);
            session.close();
            sf.close();
            return student;
        }

        public static Student updateStudent(Student student)
        {
            SessionFactory sf = getSessionFactory();
            Session session = sf.openSession();

            Transaction transaction = session.beginTransaction();
            session.merge(student);
            transaction.commit();
            session.close();
            sf.close();
            return student;
        }

        public static void removeStudent(int id)
        {
            Student student = getStudent(id);
            SessionFactory sf = getSessionFactory();
            Session session = sf.openSession();

            Transaction transaction = session.beginTransaction();
            session.remove(student);
            transaction.commit();
            session.close();
            sf.close();
            System.out.println("Student deleted:"+student);
        }

    }
