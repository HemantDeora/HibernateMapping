package com.training.util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import com.training.config.HibernateConfig;
import com.training.entities.Course;
import com.training.entities.Department;
import com.training.entities.StuCredentials;
import com.training.entities.Student;
import com.training.entities.Subject;

public class HibernateUtil {
	  private static SessionFactory sessionFactory;

	    static {

	        StandardServiceRegistry registry =
	                new StandardServiceRegistryBuilder()
	                        .applySettings(HibernateConfig.getMySQLProperties())
	                        .build();

	        Metadata metadata =
	                new MetadataSources(registry)
	                        .addAnnotatedClass(Student.class)
	                        .addAnnotatedClass(StuCredentials.class)
	                        .addAnnotatedClass(Course.class)
	                        .addAnnotatedClass(Subject.class)
	                        .addAnnotatedClass(Department.class)

	                        .buildMetadata();

	        sessionFactory = metadata.buildSessionFactory();
	    }

	    public static SessionFactory getSessionFactory() {
	        return sessionFactory;
	    }
}
