package jsf_primefaces_app;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import java.io.Serializable;

@ManagedBean
@SessionScoped
public class LoginBean implements Serializable {

    private String username;
    private String password;
    private boolean loggedIn = false;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isLoggedIn() { return loggedIn; }

    public void login() {
        if ("admin".equals(username) && "123".equals(password)) {
            loggedIn = true;
        }
    }

    public void logout() {
        loggedIn = false;
        username = "";
        password = "";
    }
    
    private boolean showLogin = false;

    public void setLoggedIn(boolean loggedIn) {
        this.loggedIn = loggedIn;
    }

    public boolean isShowLogin() {
        return showLogin;
    }

    public void setShowLogin(boolean showLogin) {
        this.showLogin = showLogin;
    }

    // appelé par bouton "Connexion"
    public void showLoginForm() {
        this.showLogin = true;
    }

}
