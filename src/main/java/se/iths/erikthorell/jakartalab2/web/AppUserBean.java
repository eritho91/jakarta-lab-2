package se.iths.erikthorell.jakartalab2.web;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import se.iths.erikthorell.jakartalab2.model.AppUser;
import se.iths.erikthorell.jakartalab2.service.AppUserService;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class AppUserBean implements Serializable {
    private String username;
    private String password;

    @Inject
    private AppUserService appUserService;

    public void save() {
        AppUser appUser = new AppUser();
        appUser.setUsername(username);
        appUser.setPassword(password);

        appUserService.saveUser(appUser);
    }

    public List<AppUser> getUsers() {
        return appUserService.findAll();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public AppUserService getAppUserService() {
        return appUserService;
    }

    public void setAppUserService(AppUserService appUserService) {
        this.appUserService = appUserService;
    }
}
