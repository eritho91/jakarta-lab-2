package se.iths.erikthorell.jakartalab2.repository;

import se.iths.erikthorell.jakartalab2.model.AppUser;

import java.util.List;

public interface AppUserRepository {
    AppUser save(AppUser appUser);
    List<AppUser> findAll();
    AppUser findByUsername(String username);
}
