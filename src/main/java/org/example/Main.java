package org.example;


import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import javax.persistence.Query;

import static jdk.internal.org.jline.utils.Colors.s;


public class Main {
    public static void main(String[] args) {
        Configuration cfg=new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Student1.class);
        SessionFactory sf=cfg.buildSessionFactory();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();

        Address add=new Address();
        add.setCity("guntur");
        add.setDno(2345);


        Student1 s=new Student1();
        s.setId(3);
        s.setName("ravi");
        s.setQualification("m tech");
        s.setAddress(add);


        Query query = session.createNativeQuery("select * from student1 where s.STUDENT_ID=?1 ",Student1.class);
        query.setParameter(1,"2");

        List<Object[]> data = query.getResultList();


        System.out.println(data);
//        Student1 data = session.get(Student1.class, 2);
//        System.out.println(data);
//        data.setQualification("phd");
//        System.out.println(data);
//        session.save(s);
        tx.commit();
        System.out.println(s);


    }
}