package id.eduparx.projek1.domain.model;

import java.util.Set;

public class User {
    private Long id;
    private String email;
    private String name;
    private String passwordHash;
    private Set<String> roles; // ADMIN atau USER
    public User() {
    }

    public User(String email, String name, String passwordHash, Set<String> roles) {
        this.id = null;
        this.email = email;
        this.name = name;
        this.passwordHash = passwordHash;
        this.roles = roles;
    }
    
    public User(Long id, String email, String name, String passwordHash, Set<String> roles) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.passwordHash = passwordHash;
        this.roles = roles;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPasswordHash() {
        return passwordHash;
    }
    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
    public Set<String> getRoles() {
        return roles;
    }
    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }
    
}
