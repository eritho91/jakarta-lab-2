package se.iths.erikthorell.jakartalab2.web;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.inject.Inject;
import se.iths.erikthorell.jakartalab2.model.AppUser;
import se.iths.erikthorell.jakartalab2.service.AppUserService;

@Named("loginBean")
@RequestScoped
public class LoginBean {

    private String username;
    private String password;
    private String errorMessage;

    @Inject
    private AppUserService service;

    @Inject
    private SessionBean sessionBean;

    public String login() {
        try {
            AppUser user = service.login(username, password);
            if(user != null) {
                sessionBean.setUser(user);
                return "chat.xhtml?faces-redirect=true";
            } else {
                errorMessage = "Fel username eller password";
                return null;
            }
        } catch(Exception e) {
            errorMessage = "Fel vid inloggning";
            return null;
        }
    }

    // getters och setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getErrorMessage() { return errorMessage; }
}
