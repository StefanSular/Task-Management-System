package org.example.Data_Access;

import java.io.Serializable;
import java.time.LocalDate;

public class User implements
        Serializable {
 private static final long
            serialVersionUID = 1L;
 private String username;
 private transient String
            password;
 private String name;
 private LocalDate birthdate;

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }
    // get and set methods
         }
