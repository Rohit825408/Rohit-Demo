package com.substring.auth.auth_app_backend.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import com.substring.auth.auth_app_backend.entities.Role;
import com.substring.auth.auth_app_backend.entities.Provider;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "users")  // FIX 1: changed table name
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_id")
    private UUID id;

    @Column(name = "email", length = 200, nullable = false)   // FIX 2: unique proper name
    private String email;

    @Column(name = "name", length = 300)  // FIX 3: proper column name
    private String name;

    private String image;

    private boolean enable = true;

    private Instant createAt = Instant.now();

    private Instant updateAT = Instant.now();

    @Enumerated(EnumType.STRING)
    private Provider provider = Provider.LOCAL;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",                          // FIX 4: proper join table name
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        if (createAt == null) createAt = now;
        updateAT = now;
    }

    @PreUpdate
    protected void onUpdate() {
        updateAT = Instant.now();
    }

    public void setProvider(Object o) {
    }
}
