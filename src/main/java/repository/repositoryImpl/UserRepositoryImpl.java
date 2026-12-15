
package repository.repositoryImpl;

import db.HibernateUtil;
import entity.User;
import org.hibernate.Session;
import repository.UserRepository;

public class UserRepositoryImpl implements UserRepository {

    @Override
    public User findByUsername(String username) {

        String hql = "FROM User WHERE username = :username";

        try (Session session = HibernateUtil.getInstance().getSession()) {

            return session.createQuery(hql, User.class)
                    .setParameter("username", username)
                    .uniqueResult();
        }
    }
}
