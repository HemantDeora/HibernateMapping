//package com.training.dao.impl;
//
//import java.util.List;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import com.training.dao.StudentDao;
//import com.training.entities.Student;
//import com.training.exception.UserDoesntExistException;
//import com.training.util.HibernateUtil;
//
//public class StudentDaoImpl implements StudentDao {
//
//    private static SessionFactory sessionFactory;
//
//    static {
//        sessionFactory = HibernateUtil.getSessionFactory();
//    }
//
//    // ✅ ADD STUDENT
//    @Override
//    public int addStudent(Student student) {
//        Transaction tx = null;
//
//        try (Session session = sessionFactory.openSession()) {
//            tx = session.beginTransaction();
//
//            session.persist(student);
//
//            tx.commit();
//            return student.getId();
//
//        } catch (Exception e) {
//            if (tx != null) tx.rollback();
//            e.printStackTrace();
//        }
//        return -1;
//    }
//
//    // ✅ UPDATE STUDENT (ALL FIELDS)
//    @Override
//    public boolean editStudent(int id, Student student) {
//        Transaction tx = null;
//
//        try (Session session = sessionFactory.openSession()) {
//            tx = session.beginTransaction();
//
//            Student existing = session.find(Student.class, id);
//
//            if (existing == null) 
//                 throw new UserDoesntExistException("Student with id " + id + " doesn't exist.");
//                existing.setName(student.getName());
//                existing.setMobileNo(student.getMobileNo());
//                existing.setPassword(student.getPassword());
//                existing.setGender(student.getGender());
//                existing.setPercentage(student.getPercentage());
//                existing.setFee(student.getFee());
//                existing.setIsMember(student.getIsMember());
//                existing.setDob(student.getDob());
//
//                // joinedAt automatically handled
//
//                session.merge(existing);
//
//                tx.commit();
//                return true;
//            
//
//        } catch (Exception e) {
//            if (tx != null) tx.rollback();
//            e.printStackTrace();
//        }
//
//        return false;
//    }
//
//    // ✅ DELETE
//    @Override
//    public boolean deleteStudentById(int id) {
//        Transaction tx = null;
//
//        try (Session session = sessionFactory.openSession()) {
//            tx = session.beginTransaction();
//
//            Student student = session.find(Student.class, id);
//
//            if (student == null) 
//            	throw new UserDoesntExistException("Student with id " + id + " doesn't exist.");
//                session.remove(student);
//                tx.commit();
//                return true;
//            
//
//        } catch (Exception e) {
//            if (tx != null) tx.rollback();
//            e.printStackTrace();
//        }
//
//        return false;
//    }
//
//    // ✅ GET BY EMAIL (LOGIN TYPE USE)
//    @Override
//    public Student getStudentByEmail(String email) {
//
//        try (Session session = sessionFactory.openSession()) {
//        	
//        	String hql = "FROM Student WHERE email = :email";
//        	
//        	return session
//        			.createQuery(hql, Student.class)
//					.setParameter("email", email)
//					.uniqueResult();
//        	
//        	}
//        }
//
//      
//
//    // ✅ GET ALL STUDENTS
//    @Override
//    public List<Student> getAllStudents() {
//
//        try (Session session = sessionFactory.openSession()) {
//
//           String hql = "FROM Student";
//
//            return session
//					.createQuery(hql, Student.class)
//					.list();
//          } 
//        }
//    }
