package se.iths.erikthorell.jakartalab2.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import se.iths.erikthorell.jakartalab2.model.AppUser;
import se.iths.erikthorell.jakartalab2.repository.AppUserRepository;

import java.util.List;

@ApplicationScoped
public class AppUserService {
    @Inject
    private AppUserRepository appUserRepository;

    @Transactional
    public void saveUser(AppUser appUser) {
        appUserRepository.save(appUser);
    }

    public List<AppUser> findAll() {
        return appUserRepository.findAll();
    }

    public AppUser login(String username, String password) {
        try {
            AppUser user = appUserRepository.findByUsername(username);
            if(user != null && user.getPassword().equals(password)) {
                return user;
            }
            return null;
        } catch(Exception e) {
            return null;
        }
    }
}
