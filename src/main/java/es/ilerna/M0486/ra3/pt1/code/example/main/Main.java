package es.ilerna.M0486.ra3.pt1.code.example.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import es.ilerna.M0486.ra3.pt1.code.example.domain.Student;

public class Main {

	public static void main(String[] args) {
	
		Session session = null;
		Transaction transaction = null;
		Scanner sc = new Scanner(System.in);
	
		try {
			session = HibernateSession.getSessionFactory().openSession();
			transaction = session.beginTransaction();
			
			Student student = new Student();
			
			System.out.print("Enter DNI: ");
			student.setDni(sc.nextLine());

			System.out.print("Enter first name: ");
			student.setFirstName(sc.nextLine());

			System.out.print("Enter last name: ");
			student.setLastName(sc.nextLine());

			System.out.print("Enter age: ");
			student.setAge(sc.nextInt());

			
			session.save(student);

			List<Student> students =
					session.createQuery("from Student", Student.class).list();

			System.out.println("Number of students in the database: " + students.size());

			for (Student studentBd : students) {
				System.out.println(studentBd.toString());
			}
			
			transaction.commit();
		} catch (Exception ex) {
			if (transaction != null) {
				transaction.rollback();
			}
			
			ex.printStackTrace();
		} finally {
			if (session != null) {
				session.close();
			}
			
			HibernateSession.getSessionFactory().close();
			sc.close();
		}
	}
}
