package se.iths.erikthorell.jakartalab2.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import se.iths.erikthorell.jakartalab2.model.AppUser;

import java.util.List;

@ApplicationScoped
public class AppUserRepositoryImpl implements AppUserRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public AppUser save(AppUser appUser) {
        em.persist(appUser);
        return appUser;
    }

    @Override
    public List<AppUser> findAll() {
        return em.createQuery("select u from AppUser u", AppUser.class)
                .getResultList();
    }

    @Override
    public AppUser findByUsername(String username) {
        try {
            return em.createQuery(
                            "SELECT u FROM AppUser u WHERE u.username = :username", AppUser.class)
                    .setParameter("username", username)
                    .getSingleResult();
        } catch(Exception e) {
            return null; // om ingen user finns
        }
    }
}
