package Model.Account;

public abstract class Account {

    private String username;
    private String password;
    private String email;
    private int ID;

    public Account(String username, String password, String email, int ID) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.ID = ID;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }
}
