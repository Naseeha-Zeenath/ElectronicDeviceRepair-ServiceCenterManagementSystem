
package db;

import entity.Customer;
import entity.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory sessionFactory;
    private static HibernateUtil instance;

    private HibernateUtil() {
        try {
            Configuration configuration =
                    new Configuration().configure();

            configuration.addAnnotatedClass(User.class);
            configuration.addAnnotatedClass(Customer.class);

            sessionFactory = configuration.buildSessionFactory();

            System.out.println("SessionFactory created successfully");

        } catch (Exception e) {
            throw new RuntimeException(
                    "SessionFactory creation failed", e);
        }
    }

    public static HibernateUtil getInstance() {
        if (instance == null) {
            instance = new HibernateUtil();
        }

        return instance;
    }

    public Session getSession() {
        return sessionFactory.openSession();
    }

    public void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }
    }
}
