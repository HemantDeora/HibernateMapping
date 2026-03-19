package com.training;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.exception.ConstraintViolationException;

import com.training.entities.Course;
import com.training.entities.Department;
import com.training.entities.StuCredentials;
import com.training.entities.Student;
import com.training.entities.Subject;
import com.training.util.HibernateUtil;

public class App {
	public static void main(String[] args) {

//        Session session = HibernateUtil
//                .getSessionFactory()
//                .openSession();
//
//        Transaction tx = session.beginTransaction();
//        Student stu=new Student("Priyanshi Keshari",12345645L,"priyanhi@gmail.com",
//        "Priy@2000", 'F', 99.4f, 2.47, true,LocalDate.of(2003, 04, 22), null);
//        session.persist(stu);
//        tx.commit();
//
//        session.close();

//		int choice = -1;
//
//		StudentDao dao = new StudentDaoImpl();
//
//		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//
//		do {
//
//			System.out.println("""
//					-------- STUDENT MANAGEMENT --------
//					1. Add Student
//					2. Edit Student
//					3. Delete Student
//					4. Get Student by Email
//					5. Get All Students
//					0. Exit
//					-----------------------------------
//					""");
//
//			try {
//
//				System.out.print("Enter choice: ");
//				choice = Integer.parseInt(br.readLine());
//
//				switch (choice) {
//
//				/* ---------------- ADD STUDENT ---------------- */
//
//				case 1:
//
//					int insertedStuId = dao.addStudent(StudentUtil.inputStudent(br));
//
//					if (insertedStuId > 0)
//						System.out.println("Student Added Successfully! ID = " + insertedStuId);
//					else
//						System.out.println("Unable to add student.");
//
//					break;
//
//				/* ---------------- EDIT STUDENT ---------------- */
//
//				case 2:
//
//					System.out.print("Enter Student ID to edit: ");
//					int editId = Integer.parseInt(br.readLine());
//
//					Student updatedStudent = StudentUtil.inputStudent(br);
//
//					boolean updated = dao.editStudent(editId, updatedStudent);
//
//					if (updated)
//						System.out.println("Student updated successfully.");
//					else
//						System.out.println("Student not found.");
//
//					break;
//
//				/* ---------------- DELETE STUDENT ---------------- */
//
//				case 3:
//
//					System.out.print("Enter Student ID to delete: ");
//					int deleteId = Integer.parseInt(br.readLine());
//
//					boolean deleted = dao.deleteStudentById(deleteId);
//
//					if (deleted)
//						System.out.println("Student deleted successfully.");
//					else
//						System.out.println("Student not found.");
//
//					break;
//
//				/* ---------------- GET BY EMAIL ---------------- */
//
//				case 4:
//
//					System.out.print("Enter Email: ");
//					String email = br.readLine();
//
//					Student student = dao.getStudentByEmail(email);
//
//					if (student != null)
//						System.out.println(student);
//					else
//						System.out.println("Student not found.");
//
//					break;
//
//				/* ---------------- GET ALL STUDENTS ---------------- */
//
//				case 5:
//
//					List<Student> students = dao.getAllStudents();
//
//					if (students.isEmpty()) {
//						System.out.println("No students found.");
//					} else {
//
//						System.out.println("\n------ STUDENT LIST ------");
//
//						for (Student s : students) {
//							System.out.println(s);
//						}
//					}
//
//					break;
//
//				case 0:
//					System.out.println("Exiting application...");
//					break;
//
//				default:
//					System.out.println("Invalid choice.");
//				}
//
//			} catch (NumberFormatException e) {
//				System.out.println("Please enter numeric value only.");
//			} catch (IOException e) {
//				System.out.println("Input error occurred.");
//			}
//
//		} while (choice != 0);

//		 Student stu=new Student("Priyanshi Keshari",12345645L, 'F', 99.4f, 2.47, true,LocalDate.of(2003, 04, 22));

//		 StuCredentials credentials=new StuCredentials("priyanshi@gmail.com","priya@2002",stu);

		Course javaFSD = new Course("Java FullStack", 50000, 16 * 6, "Ducat");
		Set<Subject> subjects = new HashSet<Subject>();
		subjects.add(new Subject("Java", List.of("OOP", "Exception Handling"), 46, 11000));
		subjects.add(new Subject("React", List.of("States", "Props", "Context API"), 26, 8000));
		subjects.add(new Subject("MySQL", List.of("CRUD", "stored procedures"), 25, 7000));
		subjects.forEach(s -> javaFSD.addSubject(s));

		Department dept = new Department("CS", "Shiwangi");
		Student stu1 = new Student("Priyanshi Keshari", 12345645L, 'F', 99.4f, 2.47, true, LocalDate.of(2003, 04, 22));
		Student stu2 = new Student("Preeti Singh", 12345645L, 'F', 99.4f, 2.47, true, LocalDate.of(2003, 04, 22));

		dept.setStudents(Set.of(stu1, stu2));

		StuCredentials credentials = new StuCredentials("priyanshi@gmail.com", "priya@2002", stu1);
		StuCredentials credentials2 = new StuCredentials("preeti@gmail.com", "preeti@2000", stu2);

		SessionFactory sf = HibernateUtil.getSessionFactory();

		Transaction tx = null;

		try (Session session = sf.openSession()) {

			tx = session.beginTransaction();

//		    session.persist(stu);
			session.persist(credentials);
			session.persist(credentials2);
			subjects.forEach(s->{
				session.persist(s);
			});
			session.persist(javaFSD);
			session.persist(dept);

			tx.commit();

		} catch (ConstraintViolationException e) {

			System.out.println("❌ Duplicate entry or constraint violation!");
			System.out.println("Message: " + e.getSQLException().getMessage());

			if (tx != null)
				tx.rollback();

		} catch (Exception e) {

//			if (tx != null)
//				tx.rollback();
			e.printStackTrace();
		}
	}

	// 1 user have only 1 Student Profile
	// 1 Course can have Many Subjects
	// Student Many-To-Many Course
}
