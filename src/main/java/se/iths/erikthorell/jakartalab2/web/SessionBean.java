package se.iths.erikthorell.jakartalab2.web;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import se.iths.erikthorell.jakartalab2.model.AppUser;

import java.io.Serializable;

@Named
@SessionScoped
public class SessionBean implements Serializable {
    private AppUser user;

    public AppUser getUser() { return user; }
    public void setUser(AppUser user) { this.user = user; }

    public String logout() {
        user = null;
        return "login.xhtml?faces-redirect=true";
    }
}
