package com.foodapp.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique = true, nullable = false)
    private String email;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    private String phone;
    @Enumerated(EnumType.STRING)
    private Role role;
    private boolean blocked = false;

    public User() {}
    public User(Long id, String name, String email, String password, String phone, Role role, boolean blocked) {
        this.id = id; this.name = name; this.email = email; this.password = password;
        this.phone = phone; this.role = role; this.blocked = blocked;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getPhone() { return phone; }
    public Role getRole() { return role; }
    public boolean isBlocked() { return blocked; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setRole(Role role) { this.role = role; }
    public void setBlocked(boolean blocked) { this.blocked = blocked; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private String name; private String email; private String password;
        private String phone; private Role role; private boolean blocked = false;
        public Builder id(Long id) { this.id = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder password(String password) { this.password = password; return this; }
        public Builder phone(String phone) { this.phone = phone; return this; }
        public Builder role(Role role) { this.role = role; return this; }
        public Builder blocked(boolean blocked) { this.blocked = blocked; return this; }
        public User build() { return new User(id, name, email, password, phone, role, blocked); }
    }
}
