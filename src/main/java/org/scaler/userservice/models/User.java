package org.scaler.userservice.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "users")
public class User extends BaseModel {

    private String name;
    private String email;
    private String password;
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "user_roles",                                 // join table
            joinColumns = @JoinColumn(name = "user_id"),        // FK to users
            inverseJoinColumns = @JoinColumn(name = "role_id")  // FK to roles
    )
    private List<Role> roles;

    /*

    cardinality

    1         M
    User --- Role => M:M
    M         1
     */
}
